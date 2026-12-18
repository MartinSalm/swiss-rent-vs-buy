package ch.rentvsbuy.model.investment;

import java.math.BigDecimal;

public record InvestmentProjectionInput(
		BigDecimal initialAmount,
		BigDecimal monthlyContribution,
		int years,
		BigDecimal annualReturnRate) {
}
