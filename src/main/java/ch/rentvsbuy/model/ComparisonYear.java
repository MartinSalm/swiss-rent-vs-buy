package ch.rentvsbuy.model;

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
