package ch.rentvsbuy.controller;

import ch.rentvsbuy.model.Commune;
import ch.rentvsbuy.service.CommuneService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/communes")
public class CommuneController {

	private final CommuneService communeService;

	public CommuneController(CommuneService communeService) {
		this.communeService = communeService;
	}

	@GetMapping
	public List<Commune> findByCanton(@RequestParam String canton) {
		return communeService.findByCanton(canton);
	}

}
