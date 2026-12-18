package ch.rentvsbuy.importer.mortgage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
@ConditionalOnProperty(name = "snb.import.enabled", havingValue = "true")
public class SnbImportScheduler {

	private static final Logger LOGGER = LoggerFactory.getLogger(SnbImportScheduler.class);

	private final MortgageRateImporter mortgageRateImporter;

	public SnbImportScheduler(MortgageRateImporter mortgageRateImporter) {
		this.mortgageRateImporter = mortgageRateImporter;
	}

	@EventListener(ApplicationReadyEvent.class)
	public void importAtStartup() {
		runImportSafely();
	}

	@Scheduled(cron = "${snb.import.cron}", zone = "Europe/Zurich")
	public void importOnSchedule() {
		runImportSafely();
	}

	private void runImportSafely() {
		try {
			mortgageRateImporter.runImport();
		}
		catch (RuntimeException exception) {
			LOGGER.error("SNB mortgage rate import could not run", exception);
		}
	}

}
