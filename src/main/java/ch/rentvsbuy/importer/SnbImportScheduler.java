package ch.rentvsbuy.importer;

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

	private final MortgageRateImporter mortgageRateImporter;

	public SnbImportScheduler(MortgageRateImporter mortgageRateImporter) {
		this.mortgageRateImporter = mortgageRateImporter;
	}

	@EventListener(ApplicationReadyEvent.class)
	public void importAtStartup() {
		mortgageRateImporter.runImport();
	}

	@Scheduled(cron = "${snb.import.cron}", zone = "Europe/Zurich")
	public void importOnSchedule() {
		mortgageRateImporter.runImport();
	}

}
