package ch.rentvsbuy.service.purchase;

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse;
import ch.rentvsbuy.dto.purchase.BankRulesRequest;
import ch.rentvsbuy.dto.purchase.CostFactorRequest;
import ch.rentvsbuy.dto.purchase.CostLineResponse;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.model.purchase.NotaryFee;
import ch.rentvsbuy.model.purchase.PrimaryResidenceRelief;
import ch.rentvsbuy.repository.CantonRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.IntStream;

@Service
public class PurchaseAnalysisService {

	private static final String TRANSFER_TAX_COMMUNAL_SHARE_CODE = "TRANSFER_TAX_COMMUNAL_SHARE";
	private static final Set<String> CANTONAL_TRANSFER_TAX_CODES =
			Set.of("TRANSFER_TAX_CANTONAL_RATE", CostFactorRequest.TRANSFER_TAX_SCALE_CODE);
	private static final Set<String> COMMUNAL_TRANSFER_TAX_CODES =
			Set.of("TRANSFER_TAX_COMMUNAL_RATE", TRANSFER_TAX_COMMUNAL_SHARE_CODE);
	private static final Set<String> SCALE_CODES =
			Set.of(CostFactorRequest.TRANSFER_TAX_SCALE_CODE, CostFactorRequest.LAND_REGISTRY_SCALE_CODE);
	private static final String MORTGAGE_TAX_CODE = "MORTGAGE_REGISTRATION_TAX_RATE";
	private static final Set<String> MORTGAGE_BASED_COST_CODES = Set.of("MORTGAGE_NOTE_FEE_RATE", MORTGAGE_TAX_CODE);
	private static final int RATIO_SCALE = 4;
	private static final int AMOUNT_SCALE = 10;

	private final FeeScaleService feeScaleService;
	private final NotaryFeeService notaryFeeService;
	private final PrimaryResidenceReliefService primaryResidenceReliefService;
	private final CantonRepository cantonRepository;

	public PurchaseAnalysisService(FeeScaleService feeScaleService, NotaryFeeService notaryFeeService,
			PrimaryResidenceReliefService primaryResidenceReliefService, CantonRepository cantonRepository) {
		this.feeScaleService = feeScaleService;
		this.notaryFeeService = notaryFeeService;
		this.primaryResidenceReliefService = primaryResidenceReliefService;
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
				.map(costFactor -> isMortgageBased(costFactor) || isRelief(costFactor)
						? null
						: priceBasedLine(costFactor, cantonCode, price))
				.toList();
		ReliefReduction relief = reliefReduction(request, cantonCode, priceBasedLines);
		BigDecimal priceBasedCosts = priceBasedLines.stream()
				.filter(Objects::nonNull)
				.map(CostLineResponse::amount)
				.reduce(BigDecimal.ZERO, BigDecimal::add)
				.subtract(relief.transferTax());
		BigDecimal mortgageBasedRate = request.costFactors().stream()
				.filter(PurchaseAnalysisService::isMortgageBased)
				.map(CostFactorRequest::rate)
				.reduce(BigDecimal.ZERO, BigDecimal::add)
				.subtract(relief.mortgageTaxRate());
		BigDecimal mortgage = mortgageAmount(price, request.ownFunds(), priceBasedCosts, mortgageBasedRate);

		List<CostLineResponse> costLines = IntStream.range(0, request.costFactors().size())
				.mapToObj(index -> priceBasedLines.get(index) != null
						? priceBasedLines.get(index)
						: mortgageBasedLine(request.costFactors().get(index), mortgage, relief))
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
				&& MORTGAGE_BASED_COST_CODES.contains(costFactor.code());
	}

	private static boolean isRelief(CostFactorRequest costFactor) {
		return costFactor.enabled() && CostFactorRequest.PRIMARY_RESIDENCE_RELIEF_CODE.equals(costFactor.code());
	}

	private ReliefReduction reliefReduction(PurchaseAnalysisRequest request, String cantonCode,
			List<CostLineResponse> priceBasedLines) {
		if (request.costFactors().stream().noneMatch(PurchaseAnalysisService::isRelief)) {
			return ReliefReduction.NONE;
		}
		PrimaryResidenceRelief relief = primaryResidenceReliefService.findRelief(cantonCode, request.price());
		BigDecimal cantonalTax = sumOf(priceBasedLines, CANTONAL_TRANSFER_TAX_CODES);
		BigDecimal communalTax = sumOf(priceBasedLines, COMMUNAL_TRANSFER_TAX_CODES);
		BigDecimal baseReductionTax = cantonalTax.add(communalTax).multiply(relief.taxableBaseReduction())
				.divide(request.price(), AMOUNT_SCALE, RoundingMode.HALF_UP);
		BigDecimal mortgageTaxRate = request.costFactors().stream()
				.filter(PurchaseAnalysisService::isMortgageBased)
				.filter(costFactor -> MORTGAGE_TAX_CODE.equals(costFactor.code()))
				.map(CostFactorRequest::rate)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		return new ReliefReduction(
				relief.transferTaxReduction().min(cantonalTax).add(baseReductionTax),
				mortgageTaxRate.multiply(relief.mortgageTaxReductionRate()));
	}

	private static BigDecimal sumOf(List<CostLineResponse> costLines, Set<String> codes) {
		return costLines.stream()
				.filter(Objects::nonNull)
				.filter(costLine -> codes.contains(costLine.code()))
				.map(CostLineResponse::amount)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	// Own funds pay the purchase costs first, so the mortgage also finances what they no longer cover.
	// Mortgage-based costs depend on the mortgage itself: M = (price - ownFunds + priceBasedCosts) / (1 - rate).
	private static BigDecimal mortgageAmount(BigDecimal price, BigDecimal ownFunds, BigDecimal priceBasedCosts,
			BigDecimal mortgageBasedRate) {
		BigDecimal amountToFinance = price.subtract(ownFunds).add(priceBasedCosts).max(BigDecimal.ZERO);
		return amountToFinance.divide(BigDecimal.ONE.subtract(mortgageBasedRate), AMOUNT_SCALE, RoundingMode.HALF_UP);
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
		if (SCALE_CODES.contains(costFactor.code())) {
			FeeScale feeScale = feeScaleService.findScale(costFactor.code(), cantonCode);
			return new CostLineResponse(costFactor.code(), toFrancs(feeScale.feeFor(price)), feeScale.sourceUrl());
		}
		if (TRANSFER_TAX_COMMUNAL_SHARE_CODE.equals(costFactor.code())) {
			BigDecimal cantonalTax = feeScaleService.findScale(CostFactorRequest.TRANSFER_TAX_SCALE_CODE, cantonCode)
					.feeFor(price);
			return new CostLineResponse(costFactor.code(), toFrancs(cantonalTax.multiply(costFactor.rate())), null);
		}
		return new CostLineResponse(costFactor.code(), toFrancs(price.multiply(costFactor.rate())), null);
	}

	private static CostLineResponse mortgageBasedLine(CostFactorRequest costFactor, BigDecimal mortgage,
			ReliefReduction relief) {
		if (isRelief(costFactor)) {
			BigDecimal reduction = relief.transferTax().add(mortgage.multiply(relief.mortgageTaxRate()));
			return new CostLineResponse(costFactor.code(), toFrancs(reduction.negate()), null);
		}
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

	private record ReliefReduction(BigDecimal transferTax, BigDecimal mortgageTaxRate) {

		private static final ReliefReduction NONE = new ReliefReduction(BigDecimal.ZERO, BigDecimal.ZERO);

	}

}
