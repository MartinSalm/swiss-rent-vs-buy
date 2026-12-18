package ch.rentvsbuy.repository;

import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.model.purchase.FeeScaleBand;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class FeeScaleRepository {

	private static final String APPLICABLE_SCALE_QUERY = """
			SELECT id, code, canton_code, minimum_fee, effective_from, source_url
			FROM fee_scale
			WHERE code = ? AND canton_code = ? AND effective_from <= ?
			ORDER BY effective_from DESC
			LIMIT 1
			""";

	private static final String APPLICABLE_SCALES_QUERY = """
			SELECT DISTINCT ON (code) id, code, canton_code, minimum_fee, effective_from, source_url
			FROM fee_scale
			WHERE canton_code = ? AND effective_from <= ?
			ORDER BY code, effective_from DESC
			""";

	private static final String BANDS_QUERY = """
			SELECT lower_bound, fixed_amount, rate FROM fee_scale_band WHERE fee_scale_id = ? ORDER BY lower_bound
			""";

	private final JdbcTemplate jdbcTemplate;

	public FeeScaleRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public Optional<FeeScale> findApplicable(String code, String cantonCode, LocalDate date) {
		return jdbcTemplate.query(APPLICABLE_SCALE_QUERY, this::mapFeeScale, code, cantonCode, date)
				.stream()
				.findFirst();
	}

	public List<FeeScale> findAllApplicable(String cantonCode, LocalDate date) {
		return jdbcTemplate.query(APPLICABLE_SCALES_QUERY, this::mapFeeScale, cantonCode, date);
	}

	private FeeScale mapFeeScale(ResultSet row, int rowNumber) throws SQLException {
		return new FeeScale(
				row.getString("code"),
				row.getString("canton_code"),
				row.getBigDecimal("minimum_fee"),
				row.getObject("effective_from", LocalDate.class),
				row.getString("source_url"),
				findBands(row.getLong("id")));
	}

	private List<FeeScaleBand> findBands(long feeScaleId) {
		return jdbcTemplate.query(BANDS_QUERY,
				(row, rowNumber) -> new FeeScaleBand(
						row.getBigDecimal("lower_bound"),
						row.getBigDecimal("fixed_amount"),
						row.getBigDecimal("rate")),
				feeScaleId);
	}

}
