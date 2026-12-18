package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.reference.Canton;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CantonRepository {

	private final JdbcTemplate jdbcTemplate;

	public CantonRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Canton> findWithNotaryScale() {
		return jdbcTemplate.query("""
				SELECT code, name FROM canton
				WHERE EXISTS (SELECT 1 FROM fee_scale
				              WHERE fee_scale.canton_code = canton.code AND fee_scale.code = 'NOTARY_SALE_FEE')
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
