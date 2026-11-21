package ch.rentvsbuy.dto.purchase;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CostFactorRequest(
		@NotBlank String code,
		boolean enabled,
		@PositiveOrZero @DecimalMax("1") BigDecimal rate) {

	@AssertTrue
	public boolean isRateProvidedWhenEnabled() {
		return !enabled || rate != null;
	}

}
