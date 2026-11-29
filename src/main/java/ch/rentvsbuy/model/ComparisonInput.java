package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record ComparisonInput(
		BigDecimal price,
		BigDecimal ownFunds,
		BigDecimal pillar2Funds,
		BigDecimal mortgage,
		BigDecimal annualAmortization,
		BigDecimal amortizationTarget,
		BigDecimal monthlyRent,
		int horizonYears,
		ComparisonAssumptions assumptions) {
}
