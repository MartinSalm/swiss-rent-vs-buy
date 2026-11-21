package ch.rentvsbuy.dto.purchase;

import java.math.BigDecimal;
import java.util.List;

public record PurchaseAnalysisResponse(
		List<CostLineResponse> costLines,
		BigDecimal totalCosts,
		BigDecimal mortgage,
		BigDecimal annualAmortization,
		BigDecimal annualTheoreticalCost,
		List<AffordabilityCheckResponse> checks,
		boolean affordable) {
}
