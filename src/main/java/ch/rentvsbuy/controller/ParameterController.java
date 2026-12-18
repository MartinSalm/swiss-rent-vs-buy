package ch.rentvsbuy.controller;

import ch.rentvsbuy.model.reference.Parameter;
import ch.rentvsbuy.service.reference.ParameterService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/parameters")
public class ParameterController {

	private final ParameterService parameterService;

	public ParameterController(ParameterService parameterService) {
		this.parameterService = parameterService;
	}

	@GetMapping
	public List<Parameter> findApplicable(
			@RequestParam String canton,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
		return parameterService.findApplicable(canton, date);
	}

}
