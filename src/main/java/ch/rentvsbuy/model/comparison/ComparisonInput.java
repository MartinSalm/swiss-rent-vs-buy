package ch.rentvsbuy.model.comparison;

import java.math.BigDecimal;

public record ComparisonInput(
		BigDecimal price,
		BigDecimal ownFunds,
		BigDecimal pillar2Funds,
		BigDecimal mortgage,
		BigDecimal annualAmortization,
		BigDecimal amortizationTarget,
		BigDecimal purchaseCosts,
		BigDecimal monthlyRent,
		BigDecimal monthlyBudget,
		int horizonYears,
		ComparisonAssumptions assumptions) {
}
