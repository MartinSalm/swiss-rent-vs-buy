package ch.rentvsbuy.importer.run;

import java.time.Instant;

public record ImportRun(
		long id,
		String source,
		Instant startedAt,
		Instant finishedAt,
		String status,
		String edition,
		int rowsInserted,
		int rowsUpdated,
		String errorMessage) {
}
