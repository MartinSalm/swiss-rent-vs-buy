package ch.rentvsbuy.importer.freshness;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.Instant;
import java.time.YearMonth;

public record DataFreshness(
		String status,
		String source,
		YearMonth latestObservation,
		Instant lastSuccessAt,
		String lastRunStatus) {

	public static final String FRESH = "FRESH";
	public static final String STALE = "STALE";

	@JsonIgnore
	public boolean isFresh() {
		return FRESH.equals(status);
	}

}
