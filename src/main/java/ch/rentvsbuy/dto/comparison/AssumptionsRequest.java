package ch.rentvsbuy.dto.comparison;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AssumptionsRequest(
		@NotNull @DecimalMin("0") @DecimalMax(value = "1", inclusive = false) BigDecimal mortgageInterestRate,
		@NotNull @DecimalMin(value = "-1", inclusive = false) @DecimalMax(value = "1", inclusive = false) BigDecimal homeGrowthRate,
		@NotNull @DecimalMin(value = "-1", inclusive = false) @DecimalMax(value = "1", inclusive = false) BigDecimal rentGrowthRate,
		@NotNull @DecimalMin(value = "-1", inclusive = false) @DecimalMax(value = "1", inclusive = false) BigDecimal etfReturnRate,
		@NotNull @DecimalMin("0") @DecimalMax(value = "1", inclusive = false) BigDecimal pillar2InterestRate,
		@NotNull @DecimalMin("0") @DecimalMax(value = "1", inclusive = false) BigDecimal maintenanceRate) {
}
