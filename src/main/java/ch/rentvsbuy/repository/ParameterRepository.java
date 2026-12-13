package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.Parameter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlParameterValue;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class ParameterRepository {

	private static final String APPLICABLE_PARAMETERS_QUERY = """
			SELECT DISTINCT ON (code) code, value, unit, canton_code, commune_bfs_number, effective_from, source_url, source_kind
			FROM parameter
			WHERE (canton_code = ? OR canton_code IS NULL)
			  AND (commune_bfs_number = ? OR commune_bfs_number IS NULL)
			  AND effective_from <= ?
			ORDER BY code, commune_bfs_number NULLS LAST, canton_code NULLS LAST, effective_from DESC
			""";

	private static final String UPSERT_NATIONAL_PARAMETER = """
			INSERT INTO parameter (code, canton_code, commune_bfs_number, value, unit, effective_from, source_url, source_kind)
			VALUES (?, NULL, NULL, ?, ?, ?, ?, ?)
			ON CONFLICT ON CONSTRAINT parameter_version_unique DO UPDATE
			SET value = EXCLUDED.value, source_url = EXCLUDED.source_url, source_kind = EXCLUDED.source_kind
			WHERE (parameter.value, parameter.source_url, parameter.source_kind)
			      IS DISTINCT FROM (EXCLUDED.value, EXCLUDED.source_url, EXCLUDED.source_kind)
			RETURNING (xmax = 0) AS inserted
			""";

	private final JdbcTemplate jdbcTemplate;

	public ParameterRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Parameter> findApplicable(String cantonCode, Integer communeBfsNumber, LocalDate date) {
		return jdbcTemplate.query(APPLICABLE_PARAMETERS_QUERY,
				(row, rowNumber) -> new Parameter(
						row.getString("code"),
						row.getBigDecimal("value").stripTrailingZeros(),
						row.getString("unit"),
						row.getString("canton_code"),
						row.getObject("commune_bfs_number", Integer.class),
						row.getObject("effective_from", LocalDate.class),
						row.getString("source_url"),
						row.getString("source_kind")),
				cantonCode, new SqlParameterValue(Types.INTEGER, communeBfsNumber), date);
	}

	public UpsertOutcome upsertNational(String code, LocalDate effectiveFrom, BigDecimal value, String unit,
			String sourceUrl, String sourceKind) {
		List<Boolean> insertedFlags = jdbcTemplate.queryForList(UPSERT_NATIONAL_PARAMETER, Boolean.class,
				code, value, unit, effectiveFrom, sourceUrl, sourceKind);
		if (insertedFlags.isEmpty()) {
			return UpsertOutcome.UNCHANGED;
		}
		return insertedFlags.getFirst() ? UpsertOutcome.INSERTED : UpsertOutcome.UPDATED;
	}

	public Optional<LocalDate> findLatestEffectiveFrom(String code) {
		return Optional.ofNullable(jdbcTemplate.queryForObject("""
				SELECT MAX(effective_from) FROM parameter
				WHERE code = ? AND canton_code IS NULL AND commune_bfs_number IS NULL
				""", LocalDate.class, code));
	}

}
