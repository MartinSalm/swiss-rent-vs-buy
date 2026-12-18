package ch.rentvsbuy.controller;

import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import ch.rentvsbuy.service.purchase.PurchaseAnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PurchaseAnalysisController {

	private final PurchaseAnalysisService purchaseAnalysisService;

	public PurchaseAnalysisController(PurchaseAnalysisService purchaseAnalysisService) {
		this.purchaseAnalysisService = purchaseAnalysisService;
	}

	@PostMapping("/api/purchase-analysis")
	public PurchaseAnalysisResponse analyse(@Valid @RequestBody PurchaseAnalysisRequest request) {
		return purchaseAnalysisService.analyse(request);
	}

}
