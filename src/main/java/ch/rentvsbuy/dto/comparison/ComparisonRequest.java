package ch.rentvsbuy.dto.comparison;

import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ComparisonRequest(
		@NotNull @Valid PurchaseAnalysisRequest purchase,
		@NotNull @PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal monthlyRent,
		@NotNull @PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal monthlyBudget,
		@Min(1) @Max(50) int horizonYears,
		@NotNull @Valid AssumptionsRequest assumptions) {
}
