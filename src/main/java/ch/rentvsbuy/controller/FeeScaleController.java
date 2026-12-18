package ch.rentvsbuy.controller;

import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.service.purchase.FeeScaleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fee-scales")
public class FeeScaleController {

	private final FeeScaleService feeScaleService;

	public FeeScaleController(FeeScaleService feeScaleService) {
		this.feeScaleService = feeScaleService;
	}

	@GetMapping
	public List<FeeScale> findByCanton(@RequestParam String canton) {
		return feeScaleService.findByCanton(canton);
	}

}
