package ch.rentvsbuy.importer.mortgage;

import ch.rentvsbuy.importer.run.ImportCounts;
import ch.rentvsbuy.importer.snb.SnbObservation;
import ch.rentvsbuy.repository.ParameterRepository;
import ch.rentvsbuy.repository.UpsertOutcome;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Component
public class MortgageRateWriter {

	public static final String PARAMETER_CODE = "MORTGAGE_INTEREST_RATE";
	static final String SOURCE_URL = "https://data.snb.ch/api/cube/zikrepro/data/csv/en?dimSel=D0(M),D1(10)";
	private static final String UNIT = "RATE";
	private static final String SOURCE_KIND = "OFFICIAL";
	private static final BigDecimal PERCENT = BigDecimal.valueOf(100);
	private static final int RATE_SCALE = 6;

	private final ParameterRepository parameterRepository;

	public MortgageRateWriter(ParameterRepository parameterRepository) {
		this.parameterRepository = parameterRepository;
	}

	@Transactional
	public ImportCounts save(List<SnbObservation> observations) {
		int inserted = 0;
		int updated = 0;
		for (SnbObservation observation : observations) {
			BigDecimal rate = observation.percent().divide(PERCENT, RATE_SCALE, RoundingMode.HALF_UP);
			UpsertOutcome outcome = parameterRepository.upsertNational(PARAMETER_CODE, observation.month().atDay(1),
					rate, UNIT, SOURCE_URL, SOURCE_KIND);
			if (outcome == UpsertOutcome.INSERTED) {
				inserted++;
			}
			else if (outcome == UpsertOutcome.UPDATED) {
				updated++;
			}
		}
		return new ImportCounts(inserted, updated);
	}

}
