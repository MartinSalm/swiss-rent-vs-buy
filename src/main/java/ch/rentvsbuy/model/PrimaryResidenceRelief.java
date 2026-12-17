package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record PrimaryResidenceRelief(
		BigDecimal maximumPrice,
		BigDecimal transferTaxReduction,
		BigDecimal mortgageTaxReductionRate) {

	public boolean appliesTo(BigDecimal price) {
		return price.compareTo(maximumPrice) <= 0;
	}

}
