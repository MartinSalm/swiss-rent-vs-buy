package ch.rentvsbuy.dto.purchase;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.Set;

public record CostFactorRequest(
		@NotBlank String code,
		boolean enabled,
		@PositiveOrZero @DecimalMax(value = "1", inclusive = false) BigDecimal rate,
		@PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal amount) {

	public static final String NOTARY_FEE_CODE = "NOTARY_FEE";
	public static final String PRIMARY_RESIDENCE_RELIEF_CODE = "PRIMARY_RESIDENCE_RELIEF";
	public static final String TRANSFER_TAX_SCALE_CODE = "TRANSFER_TAX_CANTONAL";
	public static final String LAND_REGISTRY_SCALE_CODE = "LAND_REGISTRY_FEE";

	private static final Set<String> COMPUTED_CODES = Set.of(
			NOTARY_FEE_CODE, PRIMARY_RESIDENCE_RELIEF_CODE, TRANSFER_TAX_SCALE_CODE, LAND_REGISTRY_SCALE_CODE);

	@AssertTrue
	public boolean isRateProvidedWhenEnabled() {
		return !enabled || rate != null || amount != null || COMPUTED_CODES.contains(code);
	}

}
