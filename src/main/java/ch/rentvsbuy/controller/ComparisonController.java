package ch.rentvsbuy.controller;

import ch.rentvsbuy.dto.comparison.ComparisonRequest;
import ch.rentvsbuy.dto.comparison.ComparisonResponse;
import ch.rentvsbuy.service.comparison.ComparisonService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComparisonController {

	private final ComparisonService comparisonService;

	public ComparisonController(ComparisonService comparisonService) {
		this.comparisonService = comparisonService;
	}

	@PostMapping("/api/comparison")
	public ComparisonResponse compare(@Valid @RequestBody ComparisonRequest request) {
		return comparisonService.compare(request);
	}

}
