package ch.rentvsbuy.dto.comparison;

import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import ch.rentvsbuy.model.comparison.ComparisonYear;

import java.util.List;

public record ComparisonResponse(PurchaseAnalysisResponse purchase, List<ComparisonYear> years, Integer crossingYear) {
}
