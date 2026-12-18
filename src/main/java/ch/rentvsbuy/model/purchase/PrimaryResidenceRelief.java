package ch.rentvsbuy.model.purchase;

import java.math.BigDecimal;

public record PrimaryResidenceRelief(
		BigDecimal transferTaxReduction,
		BigDecimal taxableBaseReduction,
		BigDecimal mortgageTaxReductionRate) {

	public static final PrimaryResidenceRelief NONE =
			new PrimaryResidenceRelief(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);

}
