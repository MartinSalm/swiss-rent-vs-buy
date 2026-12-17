package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.Canton;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CantonRepository {

	private final JdbcTemplate jdbcTemplate;

	public CantonRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Canton> findWithCommunes() {
		return jdbcTemplate.query("""
				SELECT code, name FROM canton
				WHERE EXISTS (SELECT 1 FROM commune WHERE commune.canton_code = canton.code)
				ORDER BY name
				""",
				(row, rowNumber) -> new Canton(row.getString("code"), row.getString("name")));
	}

	public boolean existsByCode(String cantonCode) {
		Integer cantonCount = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM canton WHERE code = ?", Integer.class, cantonCode);
		return cantonCount != null && cantonCount > 0;
	}

}
