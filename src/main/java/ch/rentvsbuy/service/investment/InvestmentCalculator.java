package ch.rentvsbuy.service.investment;

import ch.rentvsbuy.model.investment.InvestmentProjectionInput;
import ch.rentvsbuy.model.investment.InvestmentYear;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
public class InvestmentCalculator {

	private static final BigDecimal MONTHS_PER_YEAR = BigDecimal.valueOf(12);
	private static final int INTERNAL_SCALE = 10;

	public List<InvestmentYear> project(InvestmentProjectionInput input) {
		BigDecimal yearlyContribution = input.monthlyContribution().multiply(MONTHS_PER_YEAR);
		BigDecimal growthFactor = BigDecimal.ONE.add(input.annualReturnRate());
		BigDecimal contributed = input.initialAmount();
		BigDecimal invested = input.initialAmount();

		List<InvestmentYear> years = new ArrayList<>();
		years.add(toYear(0, contributed, invested));
		for (int year = 1; year <= input.years(); year++) {
			contributed = contributed.add(yearlyContribution);
			invested = invested.multiply(growthFactor).setScale(INTERNAL_SCALE, RoundingMode.HALF_UP)
					.add(yearlyContribution);
			years.add(toYear(year, contributed, invested));
		}
		return years;
	}

	private static InvestmentYear toYear(int year, BigDecimal contributed, BigDecimal invested) {
		return new InvestmentYear(year, toFrancs(contributed), toFrancs(invested));
	}

	private static BigDecimal toFrancs(BigDecimal amount) {
		return amount.setScale(0, RoundingMode.HALF_UP);
	}

}
