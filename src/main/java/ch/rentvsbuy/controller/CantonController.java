package ch.rentvsbuy.controller;

import ch.rentvsbuy.model.reference.Canton;
import ch.rentvsbuy.service.reference.CantonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cantons")
public class CantonController {

	private final CantonService cantonService;

	public CantonController(CantonService cantonService) {
		this.cantonService = cantonService;
	}

	@GetMapping
	public List<Canton> findSupported() {
		return cantonService.findSupported();
	}

}
