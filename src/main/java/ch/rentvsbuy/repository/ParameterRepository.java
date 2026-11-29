package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.Parameter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlParameterValue;
import org.springframework.stereotype.Repository;

import java.sql.Types;
import java.time.LocalDate;
import java.util.List;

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

}
