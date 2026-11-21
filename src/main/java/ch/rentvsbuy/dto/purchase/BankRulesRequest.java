package ch.rentvsbuy.dto.purchase;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record BankRulesRequest(
		@NotNull @PositiveOrZero @DecimalMax("1") BigDecimal minOwnFundsRate,
		@NotNull @PositiveOrZero @DecimalMax("1") BigDecimal minHardEquityRate,
		@NotNull @PositiveOrZero @DecimalMax("1") BigDecimal amortizationTargetLtv,
		@Positive @Max(100) int amortizationYears,
		@NotNull @PositiveOrZero @DecimalMax("1") BigDecimal notionalInterestRate,
		@NotNull @PositiveOrZero @DecimalMax("1") BigDecimal maintenanceRate,
		@NotNull @Positive @DecimalMax("1") BigDecimal maxIncomeRatio) {
}
