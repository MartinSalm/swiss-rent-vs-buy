package ch.rentvsbuy.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CantonRepository {

	private final JdbcTemplate jdbcTemplate;

	public CantonRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public boolean existsByCode(String cantonCode) {
		Integer cantonCount = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM canton WHERE code = ?", Integer.class, cantonCode);
		return cantonCount != null && cantonCount > 0;
	}

}
