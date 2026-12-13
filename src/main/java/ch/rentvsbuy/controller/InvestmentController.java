package ch.rentvsbuy.controller;

import ch.rentvsbuy.dto.investment.InvestmentProjectionRequest;
import ch.rentvsbuy.dto.investment.InvestmentProjectionResponse;
import ch.rentvsbuy.model.InvestmentProjectionInput;
import ch.rentvsbuy.service.InvestmentCalculator;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvestmentController {

	private final InvestmentCalculator investmentCalculator;

	public InvestmentController(InvestmentCalculator investmentCalculator) {
		this.investmentCalculator = investmentCalculator;
	}

	@PostMapping("/api/investment/projection")
	public InvestmentProjectionResponse project(@Valid @RequestBody InvestmentProjectionRequest request) {
		InvestmentProjectionInput input = new InvestmentProjectionInput(request.initialAmount(),
				request.monthlyContribution(), request.years(), request.annualReturnRate());
		return new InvestmentProjectionResponse(investmentCalculator.project(input));
	}

}
