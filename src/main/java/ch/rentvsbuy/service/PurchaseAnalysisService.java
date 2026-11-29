package ch.rentvsbuy.service;

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse;
import ch.rentvsbuy.dto.purchase.BankRulesRequest;
import ch.rentvsbuy.dto.purchase.CostFactorRequest;
import ch.rentvsbuy.dto.purchase.CostLineResponse;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.model.NotaryFee;
import ch.rentvsbuy.repository.CantonRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.IntStream;

@Service
public class PurchaseAnalysisService {

	private static final String MORTGAGE_BASED_COST_CODE = "MORTGAGE_NOTE_FEE_RATE";
	private static final int RATIO_SCALE = 4;
	private static final int MORTGAGE_SCALE = 10;

	private final NotaryFeeService notaryFeeService;
	private final CantonRepository cantonRepository;

	public PurchaseAnalysisService(NotaryFeeService notaryFeeService, CantonRepository cantonRepository) {
		this.notaryFeeService = notaryFeeService;
		this.cantonRepository = cantonRepository;
	}

	public PurchaseAnalysisResponse analyse(PurchaseAnalysisRequest request) {
		String cantonCode = request.cantonCode().toUpperCase(Locale.ROOT);
		if (!cantonRepository.existsByCode(cantonCode)) {
			throw new CantonNotFoundException(request.cantonCode());
		}
		BankRulesRequest bankRules = request.bankRules();
		BigDecimal price = request.price();
		List<CostLineResponse> priceBasedLines = request.costFactors().stream()
				.map(costFactor -> isMortgageBased(costFactor) ? null : priceBasedLine(costFactor, cantonCode, price))
				.toList();
		BigDecimal priceBasedCosts = priceBasedLines.stream()
				.filter(Objects::nonNull)
				.map(CostLineResponse::amount)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		BigDecimal mortgageBasedRate = request.costFactors().stream()
				.filter(PurchaseAnalysisService::isMortgageBased)
				.map(CostFactorRequest::rate)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		BigDecimal mortgage = mortgageAmount(price, request.ownFunds(), priceBasedCosts, mortgageBasedRate);

		List<CostLineResponse> costLines = IntStream.range(0, request.costFactors().size())
				.mapToObj(index -> priceBasedLines.get(index) != null
						? priceBasedLines.get(index)
						: mortgageBasedLine(request.costFactors().get(index), mortgage))
				.toList();
		BigDecimal totalCosts = costLines.stream()
				.map(CostLineResponse::amount)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		BigDecimal amortizationTarget = price.multiply(bankRules.amortizationTargetLtv());
		BigDecimal annualAmortization = mortgage.subtract(amortizationTarget).max(BigDecimal.ZERO)
				.divide(BigDecimal.valueOf(bankRules.amortizationYears()), 2, RoundingMode.HALF_UP);
		BigDecimal annualTheoreticalCost = mortgage.multiply(bankRules.notionalInterestRate())
				.add(price.multiply(bankRules.maintenanceRate()))
				.add(annualAmortization);

		List<AffordabilityCheckResponse> checks = List.of(
				ownFundsCheck(request, totalCosts),
				hardEquityCheck(request),
				incomeRatioCheck(request, annualTheoreticalCost));
		boolean affordable = checks.stream().allMatch(AffordabilityCheckResponse::passed);

		return new PurchaseAnalysisResponse(costLines, totalCosts, toFrancs(mortgage), toFrancs(annualAmortization),
				toFrancs(annualTheoreticalCost), checks, affordable);
	}

	private static boolean isMortgageBased(CostFactorRequest costFactor) {
		return costFactor.enabled() && costFactor.amount() == null
				&& MORTGAGE_BASED_COST_CODE.equals(costFactor.code());
	}

	// Own funds pay the purchase costs first, so the mortgage also finances what they no longer cover.
	// Mortgage-based costs depend on the mortgage itself: M = (price - ownFunds + priceBasedCosts) / (1 - rate).
	private static BigDecimal mortgageAmount(BigDecimal price, BigDecimal ownFunds, BigDecimal priceBasedCosts,
			BigDecimal mortgageBasedRate) {
		BigDecimal amountToFinance = price.subtract(ownFunds).add(priceBasedCosts).max(BigDecimal.ZERO);
		return amountToFinance.divide(BigDecimal.ONE.subtract(mortgageBasedRate), MORTGAGE_SCALE, RoundingMode.HALF_UP);
	}

	private CostLineResponse priceBasedLine(CostFactorRequest costFactor, String cantonCode, BigDecimal price) {
		if (!costFactor.enabled()) {
			return new CostLineResponse(costFactor.code(), BigDecimal.ZERO, null);
		}
		if (costFactor.amount() != null) {
			return new CostLineResponse(costFactor.code(), toFrancs(costFactor.amount()), null);
		}
		if (CostFactorRequest.NOTARY_FEE_CODE.equals(costFactor.code())) {
			NotaryFee notaryFee = notaryFeeService.saleFee(cantonCode, price);
			return new CostLineResponse(costFactor.code(), notaryFee.amount(), notaryFee.sourceUrl());
		}
		return new CostLineResponse(costFactor.code(), toFrancs(price.multiply(costFactor.rate())), null);
	}

	private static CostLineResponse mortgageBasedLine(CostFactorRequest costFactor, BigDecimal mortgage) {
		return new CostLineResponse(costFactor.code(), toFrancs(mortgage.multiply(costFactor.rate())), null);
	}

	private static AffordabilityCheckResponse ownFundsCheck(PurchaseAnalysisRequest request, BigDecimal totalCosts) {
		BigDecimal required = toFrancs(request.price().multiply(request.bankRules().minOwnFundsRate()).add(totalCosts));
		BigDecimal actual = toFrancs(request.ownFunds());
		return new AffordabilityCheckResponse("OWN_FUNDS", required, actual, actual.compareTo(required) >= 0);
	}

	private static AffordabilityCheckResponse hardEquityCheck(PurchaseAnalysisRequest request) {
		BigDecimal required = toFrancs(request.price().multiply(request.bankRules().minHardEquityRate()));
		BigDecimal actual = toFrancs(request.ownFunds().subtract(request.pillar2Funds()));
		return new AffordabilityCheckResponse("HARD_EQUITY", required, actual, actual.compareTo(required) >= 0);
	}

	private static AffordabilityCheckResponse incomeRatioCheck(PurchaseAnalysisRequest request,
			BigDecimal annualTheoreticalCost) {
		BigDecimal required = request.bankRules().maxIncomeRatio();
		BigDecimal actual = annualTheoreticalCost.divide(request.grossAnnualIncome(), RATIO_SCALE, RoundingMode.HALF_UP);
		return new AffordabilityCheckResponse("INCOME_RATIO", required, actual, actual.compareTo(required) <= 0);
	}

	private static BigDecimal toFrancs(BigDecimal amount) {
		return amount.setScale(0, RoundingMode.HALF_UP);
	}

}
