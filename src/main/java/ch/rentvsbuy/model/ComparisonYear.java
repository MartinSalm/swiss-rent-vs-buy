package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record ComparisonYear(
		int year,
		BigDecimal buyerNetWorth,
		BigDecimal renterNetWorth,
		BigDecimal buyerHomeEquity,
		BigDecimal buyerPortfolio,
		BigDecimal renterPortfolio,
		BigDecimal buyerAnnualCost,
		BigDecimal renterAnnualRent) {
}
