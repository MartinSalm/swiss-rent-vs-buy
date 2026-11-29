package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record ComparisonAssumptions(
		BigDecimal mortgageInterestRate,
		BigDecimal homeGrowthRate,
		BigDecimal rentGrowthRate,
		BigDecimal etfReturnRate,
		BigDecimal pillar2InterestRate,
		BigDecimal maintenanceRate) {
}
