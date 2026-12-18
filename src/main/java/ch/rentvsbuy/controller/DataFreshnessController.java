package ch.rentvsbuy.controller;

import ch.rentvsbuy.importer.freshness.DataFreshness;
import ch.rentvsbuy.importer.freshness.DataFreshnessService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataFreshnessController {

	private final DataFreshnessService dataFreshnessService;

	public DataFreshnessController(DataFreshnessService dataFreshnessService) {
		this.dataFreshnessService = dataFreshnessService;
	}

	@GetMapping("/api/data-freshness")
	public ResponseEntity<DataFreshness> dataFreshness() {
		DataFreshness freshness = dataFreshnessService.check();
		HttpStatus status = freshness.isFresh() ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE;
		return ResponseEntity.status(status).body(freshness);
	}

}
