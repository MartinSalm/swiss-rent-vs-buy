package ch.rentvsbuy.importer.freshness;

import ch.rentvsbuy.importer.mortgage.MortgageRateImporter;
import ch.rentvsbuy.importer.mortgage.MortgageRateWriter;
import ch.rentvsbuy.importer.run.ImportRun;
import ch.rentvsbuy.importer.run.ImportRunRepository;
import ch.rentvsbuy.repository.ParameterRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;

@Service
public class DataFreshnessService {

	private final ImportRunRepository importRunRepository;
	private final ParameterRepository parameterRepository;
	private final Clock clock;
	private final Duration maxAge;

	public DataFreshnessService(ImportRunRepository importRunRepository, ParameterRepository parameterRepository,
			Clock clock, @Value("${snb.import.max-age}") Duration maxAge) {
		this.importRunRepository = importRunRepository;
		this.parameterRepository = parameterRepository;
		this.clock = clock;
		this.maxAge = maxAge;
	}

	public DataFreshness check() {
		Optional<ImportRun> lastSuccess = importRunRepository.findLastSuccess(MortgageRateImporter.SOURCE);
		Optional<YearMonth> latestObservation = parameterRepository
				.findLatestEffectiveFrom(MortgageRateWriter.PARAMETER_CODE)
				.map(YearMonth::from);
		String lastRunStatus = importRunRepository.findLast(MortgageRateImporter.SOURCE).map(ImportRun::status)
				.orElse(null);
		boolean fresh = lastSuccess.isPresent() && latestObservation.isPresent()
				&& !isTooOld(latestObservation.get());
		return new DataFreshness(fresh ? DataFreshness.FRESH : DataFreshness.STALE, MortgageRateImporter.SOURCE,
				latestObservation.orElse(null), lastSuccess.map(ImportRun::finishedAt).orElse(null), lastRunStatus);
	}

	private boolean isTooOld(YearMonth latestObservation) {
		LocalDate staleAfter = latestObservation.atEndOfMonth().plusDays(maxAge.toDays());
		return LocalDate.now(clock).isAfter(staleAfter);
	}

}
