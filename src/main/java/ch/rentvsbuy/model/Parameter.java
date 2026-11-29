package ch.rentvsbuy.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Parameter(
		String code,
		BigDecimal value,
		String unit,
		String cantonCode,
		Integer communeBfsNumber,
		LocalDate effectiveFrom,
		String sourceUrl,
		String sourceKind) {
}
