package ch.rentvsbuy.model.comparison;

import java.math.BigDecimal;

public record ComparisonYear(
		int year,
		BigDecimal buyerNetWorth,
		BigDecimal renterNetWorth,
		BigDecimal renterPortfolio,
		BigDecimal buyerPortfolio,
		BigDecimal buyerAnnualCost,
		BigDecimal renterAnnualRent,
		BigDecimal buyerMonthlySavings,
		BigDecimal renterMonthlySavings) {
}
