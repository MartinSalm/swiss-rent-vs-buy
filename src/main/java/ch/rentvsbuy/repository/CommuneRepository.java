package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.Commune;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommuneRepository {

	private final JdbcTemplate jdbcTemplate;

	public CommuneRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Commune> findByCanton(String cantonCode) {
		return jdbcTemplate.query(
				"SELECT bfs_number, name FROM commune WHERE canton_code = ? ORDER BY name",
				(row, rowNumber) -> new Commune(row.getInt("bfs_number"), row.getString("name")),
				cantonCode);
	}

	public boolean existsInCanton(int bfsNumber, String cantonCode) {
		Integer communeCount = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM commune WHERE bfs_number = ? AND canton_code = ?",
				Integer.class, bfsNumber, cantonCode);
		return communeCount != null && communeCount > 0;
	}

}
