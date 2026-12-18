package ch.rentvsbuy.importer.mortgage;

import ch.rentvsbuy.importer.run.ImportCounts;
import ch.rentvsbuy.importer.run.ImportRun;
import ch.rentvsbuy.importer.run.ImportRunRepository;
import ch.rentvsbuy.importer.run.ImportStatus;
import ch.rentvsbuy.importer.snb.SnbClient;
import ch.rentvsbuy.importer.snb.SnbCsvParser;
import ch.rentvsbuy.importer.snb.SnbObservation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.util.List;
import java.util.Optional;

@Component
public class MortgageRateImporter {

	public static final String SOURCE = "SNB_ZIKREPRO_M_10";
	private static final Logger LOGGER = LoggerFactory.getLogger(MortgageRateImporter.class);

	private final SnbClient snbClient;
	private final MortgageRateWriter mortgageRateWriter;
	private final ImportRunRepository importRunRepository;
	private final Clock clock;

	public MortgageRateImporter(SnbClient snbClient, MortgageRateWriter mortgageRateWriter,
			ImportRunRepository importRunRepository, Clock clock) {
		this.snbClient = snbClient;
		this.mortgageRateWriter = mortgageRateWriter;
		this.importRunRepository = importRunRepository;
		this.clock = clock;
	}

	public ImportStatus runImport() {
		long runId = importRunRepository.start(SOURCE, clock.instant());
		String edition = null;
		try {
			edition = snbClient.fetchMortgageRateEdition();
			Optional<String> importedEdition = importRunRepository.findLastSuccess(SOURCE).map(ImportRun::edition);
			if (importedEdition.isPresent() && importedEdition.get().equals(edition)) {
				importRunRepository.finish(runId, ImportStatus.SKIPPED, clock.instant(), edition, 0, 0, null);
				LOGGER.info("SNB mortgage rates: edition {} already imported, skipped", edition);
				return ImportStatus.SKIPPED;
			}
			List<SnbObservation> observations = SnbCsvParser.parse(snbClient.fetchMortgageRateCsv());
			ImportCounts counts = mortgageRateWriter.save(observations);
			importRunRepository.finish(runId, ImportStatus.SUCCESS, clock.instant(), edition, counts.inserted(),
					counts.updated(), null);
			LOGGER.info("SNB mortgage rates: edition {} imported ({} inserted, {} updated)", edition,
					counts.inserted(), counts.updated());
			return ImportStatus.SUCCESS;
		}
		catch (RuntimeException exception) {
			importRunRepository.finish(runId, ImportStatus.FAILED, clock.instant(), edition, 0, 0,
					exception.getMessage());
			LOGGER.error("SNB mortgage rate import failed", exception);
			return ImportStatus.FAILED;
		}
	}

}
