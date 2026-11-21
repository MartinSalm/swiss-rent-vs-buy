package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.Parameter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class ParameterRepository {

	private static final String APPLICABLE_PARAMETERS_QUERY = """
			SELECT DISTINCT ON (code) code, value, unit, canton_code, effective_from, source_url
			FROM parameter
			WHERE (canton_code = ? OR canton_code IS NULL)
			  AND effective_from <= ?
			ORDER BY code, effective_from DESC, canton_code NULLS LAST
			""";

	private final JdbcTemplate jdbcTemplate;

	public ParameterRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Parameter> findApplicable(String cantonCode, LocalDate date) {
		return jdbcTemplate.query(APPLICABLE_PARAMETERS_QUERY,
				(row, rowNumber) -> new Parameter(
						row.getString("code"),
						row.getBigDecimal("value").stripTrailingZeros(),
						row.getString("unit"),
						row.getString("canton_code"),
						row.getObject("effective_from", LocalDate.class),
						row.getString("source_url")),
				cantonCode, date);
	}

}
