package ch.rentvsbuy.service;

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse;
import ch.rentvsbuy.dto.purchase.BankRulesRequest;
import ch.rentvsbuy.dto.purchase.CostFactorRequest;
import ch.rentvsbuy.dto.purchase.CostLineResponse;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PurchaseAnalysisService {

	private static final String MORTGAGE_BASED_COST_CODE = "MORTGAGE_NOTE_FEE_RATE";
	private static final int RATIO_SCALE = 4;

	public PurchaseAnalysisResponse analyse(PurchaseAnalysisRequest request) {
		BankRulesRequest bankRules = request.bankRules();
		BigDecimal price = request.price();
		BigDecimal mortgage = price.subtract(request.ownFunds()).max(BigDecimal.ZERO);

		List<CostLineResponse> costLines = request.costFactors().stream()
				.map(costFactor -> new CostLineResponse(costFactor.code(), costAmount(costFactor, price, mortgage)))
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

	private static BigDecimal costAmount(CostFactorRequest costFactor, BigDecimal price, BigDecimal mortgage) {
		if (!costFactor.enabled() || costFactor.rate() == null) {
			return BigDecimal.ZERO;
		}
		BigDecimal basis = MORTGAGE_BASED_COST_CODE.equals(costFactor.code()) ? mortgage : price;
		return toFrancs(basis.multiply(costFactor.rate()));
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
