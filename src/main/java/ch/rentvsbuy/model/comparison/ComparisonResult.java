package ch.rentvsbuy.model.comparison;

import java.util.List;

public record ComparisonResult(List<ComparisonYear> years, Integer crossingYear) {
}
