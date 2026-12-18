package ch.rentvsbuy.importer.run;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;

@Repository
public class ImportRunRepository {

	private static final String SELECT_RUN = """
			SELECT id, source, started_at, finished_at, status, edition, rows_inserted, rows_updated, error_message
			FROM import_run
			""";
	private static final RowMapper<ImportRun> IMPORT_RUN_MAPPER = (row, rowNumber) -> new ImportRun(
			row.getLong("id"),
			row.getString("source"),
			row.getTimestamp("started_at").toInstant(),
			toInstant(row.getTimestamp("finished_at")),
			row.getString("status"),
			row.getString("edition"),
			row.getInt("rows_inserted"),
			row.getInt("rows_updated"),
			row.getString("error_message"));

	private final JdbcTemplate jdbcTemplate;

	public ImportRunRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public long start(String source, Instant startedAt) {
		return jdbcTemplate.queryForObject(
				"INSERT INTO import_run (source, started_at, status) VALUES (?, ?, 'RUNNING') RETURNING id",
				Long.class, source, Timestamp.from(startedAt));
	}

	public void finish(long runId, ImportStatus status, Instant finishedAt, String edition, int rowsInserted,
			int rowsUpdated, String errorMessage) {
		jdbcTemplate.update("""
				UPDATE import_run
				SET status = ?, finished_at = ?, edition = ?, rows_inserted = ?, rows_updated = ?, error_message = ?
				WHERE id = ?
				""", status.name(), Timestamp.from(finishedAt), edition, rowsInserted, rowsUpdated, errorMessage, runId);
	}

	public Optional<ImportRun> findLastSuccess(String source) {
		return jdbcTemplate.query(SELECT_RUN + " WHERE source = ? AND status = 'SUCCESS' ORDER BY started_at DESC, id DESC LIMIT 1",
				IMPORT_RUN_MAPPER, source).stream().findFirst();
	}

	public Optional<ImportRun> findLast(String source) {
		return jdbcTemplate.query(SELECT_RUN + " WHERE source = ? ORDER BY started_at DESC, id DESC LIMIT 1",
				IMPORT_RUN_MAPPER, source).stream().findFirst();
	}

	private static Instant toInstant(Timestamp timestamp) {
		return timestamp == null ? null : timestamp.toInstant();
	}

}
