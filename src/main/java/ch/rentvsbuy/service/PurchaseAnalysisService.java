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

@Service
public class PurchaseAnalysisService {

	private static final String MORTGAGE_BASED_COST_CODE = "MORTGAGE_NOTE_FEE_RATE";
	private static final int RATIO_SCALE = 4;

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
		BigDecimal mortgage = price.subtract(request.ownFunds()).max(BigDecimal.ZERO);

		List<CostLineResponse> costLines = request.costFactors().stream()
				.map(costFactor -> costLine(costFactor, cantonCode, price, mortgage))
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

	private CostLineResponse costLine(CostFactorRequest costFactor, String cantonCode, BigDecimal price,
			BigDecimal mortgage) {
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
		BigDecimal basis = MORTGAGE_BASED_COST_CODE.equals(costFactor.code()) ? mortgage : price;
		return new CostLineResponse(costFactor.code(), toFrancs(basis.multiply(costFactor.rate())), null);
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
