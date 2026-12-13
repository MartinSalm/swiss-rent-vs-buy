package ch.rentvsbuy.importer;

import java.math.BigDecimal;
import java.time.YearMonth;

public record SnbObservation(YearMonth month, BigDecimal percent) {
}
