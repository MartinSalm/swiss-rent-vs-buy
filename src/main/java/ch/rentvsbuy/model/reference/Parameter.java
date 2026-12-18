package ch.rentvsbuy.model.reference;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Parameter(
		String code,
		BigDecimal value,
		String unit,
		String cantonCode,
		LocalDate effectiveFrom,
		String sourceUrl,
		String sourceKind) {
}
