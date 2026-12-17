package ch.rentvsbuy.dto.purchase;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CostFactorRequest(
		@NotBlank String code,
		boolean enabled,
		@PositiveOrZero @DecimalMax(value = "1", inclusive = false) BigDecimal rate,
		@PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal amount) {

	public static final String NOTARY_FEE_CODE = "NOTARY_FEE";
	public static final String PRIMARY_RESIDENCE_RELIEF_CODE = "PRIMARY_RESIDENCE_RELIEF";

	@AssertTrue
	public boolean isRateProvidedWhenEnabled() {
		return !enabled || rate != null || amount != null || NOTARY_FEE_CODE.equals(code)
				|| PRIMARY_RESIDENCE_RELIEF_CODE.equals(code);
	}

}
