package ch.rentvsbuy.service.comparison;

import ch.rentvsbuy.model.comparison.ComparisonAssumptions;
import ch.rentvsbuy.model.comparison.ComparisonInput;
import ch.rentvsbuy.model.comparison.ComparisonResult;
import ch.rentvsbuy.model.comparison.ComparisonYear;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
public class ComparisonCalculator {

	private static final BigDecimal MONTHS_PER_YEAR = BigDecimal.valueOf(12);
	private static final int INTERNAL_SCALE = 10;

	public ComparisonResult simulate(ComparisonInput input) {
		ComparisonAssumptions assumptions = input.assumptions();
		BigDecimal homeValue = input.price();
		BigDecimal mortgage = input.mortgage();
		BigDecimal renterPortfolio = input.ownFunds().subtract(input.pillar2Funds());
		BigDecimal renterPillar2 = input.pillar2Funds();
		BigDecimal buyerPortfolio = input.ownFunds().subtract(input.price()).subtract(input.purchaseCosts())
				.max(BigDecimal.ZERO);
		BigDecimal yearlyBudget = input.monthlyBudget().multiply(MONTHS_PER_YEAR);
		BigDecimal yearlyRent = input.monthlyRent().multiply(MONTHS_PER_YEAR);

		List<ComparisonYear> years = new ArrayList<>();
		years.add(toYear(0, homeValue, mortgage, buyerPortfolio, renterPortfolio, renterPillar2,
				BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));

		for (int year = 1; year <= input.horizonYears(); year++) {
			BigDecimal interest = mortgage.multiply(assumptions.mortgageInterestRate())
					.setScale(INTERNAL_SCALE, RoundingMode.HALF_UP);
			BigDecimal maintenance = homeValue.multiply(assumptions.maintenanceRate())
					.setScale(INTERNAL_SCALE, RoundingMode.HALF_UP);
			BigDecimal amortization = input.annualAmortization()
					.min(mortgage.subtract(input.amortizationTarget()).max(BigDecimal.ZERO));
			BigDecimal buyerCost = interest.add(maintenance).add(amortization);
			BigDecimal buyerSavings = yearlyBudget.subtract(buyerCost);
			BigDecimal renterSavings = yearlyBudget.subtract(yearlyRent);

			mortgage = mortgage.subtract(amortization);
			homeValue = grow(homeValue, assumptions.homeGrowthRate());
			buyerPortfolio = grow(buyerPortfolio, assumptions.etfReturnRate()).add(buyerSavings);
			renterPortfolio = grow(renterPortfolio, assumptions.etfReturnRate()).add(renterSavings);
			renterPillar2 = grow(renterPillar2, assumptions.pillar2InterestRate());

			years.add(toYear(year, homeValue, mortgage, buyerPortfolio, renterPortfolio, renterPillar2,
					buyerCost, yearlyRent, buyerSavings, renterSavings));
			yearlyRent = grow(yearlyRent, assumptions.rentGrowthRate());
		}

		List<BigDecimal> buyerNetWorths = years.stream().map(ComparisonYear::buyerNetWorth).toList();
		List<BigDecimal> renterNetWorths = years.stream().map(ComparisonYear::renterNetWorth).toList();
		return new ComparisonResult(years, crossingYear(buyerNetWorths, renterNetWorths));
	}

	static Integer crossingYear(List<BigDecimal> buyerNetWorths, List<BigDecimal> renterNetWorths) {
		Integer crossingYear = null;
		for (int year = buyerNetWorths.size() - 1; year >= 0; year--) {
			if (buyerNetWorths.get(year).compareTo(renterNetWorths.get(year)) < 0) {
				break;
			}
			crossingYear = year;
		}
		return crossingYear;
	}

	private static BigDecimal grow(BigDecimal amount, BigDecimal rate) {
		return amount.multiply(BigDecimal.ONE.add(rate)).setScale(INTERNAL_SCALE, RoundingMode.HALF_UP);
	}

	private static ComparisonYear toYear(int year, BigDecimal homeValue, BigDecimal mortgage, BigDecimal buyerPortfolio,
			BigDecimal renterPortfolio, BigDecimal renterPillar2, BigDecimal buyerCost, BigDecimal rent,
			BigDecimal buyerSavings, BigDecimal renterSavings) {
		BigDecimal homeEquity = homeValue.subtract(mortgage);
		return new ComparisonYear(year,
				toFrancs(homeEquity.add(buyerPortfolio)),
				toFrancs(renterPortfolio.add(renterPillar2)),
				toFrancs(renterPortfolio),
				toFrancs(buyerPortfolio),
				toFrancs(buyerCost),
				toFrancs(rent),
				toFrancs(perMonth(buyerSavings)),
				toFrancs(perMonth(renterSavings)));
	}

	private static BigDecimal perMonth(BigDecimal yearlyAmount) {
		return yearlyAmount.divide(MONTHS_PER_YEAR, INTERNAL_SCALE, RoundingMode.HALF_UP);
	}

	private static BigDecimal toFrancs(BigDecimal amount) {
		return amount.setScale(0, RoundingMode.HALF_UP);
	}

}
