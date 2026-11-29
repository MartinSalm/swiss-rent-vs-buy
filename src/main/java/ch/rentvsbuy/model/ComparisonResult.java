package ch.rentvsbuy.model;

import java.util.List;

public record ComparisonResult(List<ComparisonYear> years, Integer crossingYear) {
}
