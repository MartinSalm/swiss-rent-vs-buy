package ch.rentvsbuy.dto.investment;

import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record InvestmentProjectionRequest(
		@NotNull @PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal initialAmount,
		@NotNull @PositiveOrZero @DecimalMax(PurchaseAnalysisRequest.MAX_AMOUNT) BigDecimal monthlyContribution,
		@Min(1) @Max(50) int years,
		@NotNull @DecimalMin(value = "-1", inclusive = false) @DecimalMax(value = "1", inclusive = false) BigDecimal annualReturnRate) {
}
