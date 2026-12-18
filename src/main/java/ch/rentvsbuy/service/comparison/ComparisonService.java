package ch.rentvsbuy.service.comparison;

import ch.rentvsbuy.dto.comparison.AssumptionsRequest;
import ch.rentvsbuy.dto.comparison.ComparisonRequest;
import ch.rentvsbuy.dto.comparison.ComparisonResponse;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest;
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse;
import ch.rentvsbuy.model.comparison.ComparisonAssumptions;
import ch.rentvsbuy.model.comparison.ComparisonInput;
import ch.rentvsbuy.model.comparison.ComparisonResult;
import ch.rentvsbuy.service.purchase.PurchaseAnalysisService;
import org.springframework.stereotype.Service;

@Service
public class ComparisonService {

	private final PurchaseAnalysisService purchaseAnalysisService;
	private final ComparisonCalculator comparisonCalculator;

	public ComparisonService(PurchaseAnalysisService purchaseAnalysisService, ComparisonCalculator comparisonCalculator) {
		this.purchaseAnalysisService = purchaseAnalysisService;
		this.comparisonCalculator = comparisonCalculator;
	}

	public ComparisonResponse compare(ComparisonRequest request) {
		PurchaseAnalysisRequest purchaseRequest = request.purchase();
		PurchaseAnalysisResponse purchaseAnalysis = purchaseAnalysisService.analyse(purchaseRequest);
		AssumptionsRequest assumptions = request.assumptions();
		ComparisonInput comparisonInput = new ComparisonInput(
				purchaseRequest.price(),
				purchaseRequest.ownFunds(),
				purchaseRequest.pillar2Funds(),
				purchaseAnalysis.mortgage(),
				purchaseAnalysis.annualAmortization(),
				purchaseRequest.price().multiply(purchaseRequest.bankRules().amortizationTargetLtv()),
				purchaseAnalysis.totalCosts(),
				request.monthlyRent(),
				request.monthlyBudget(),
				request.horizonYears(),
				new ComparisonAssumptions(
						assumptions.mortgageInterestRate(),
						assumptions.homeGrowthRate(),
						assumptions.rentGrowthRate(),
						assumptions.etfReturnRate(),
						assumptions.pillar2InterestRate(),
						assumptions.maintenanceRate()));
		ComparisonResult comparisonResult = comparisonCalculator.simulate(comparisonInput);
		return new ComparisonResponse(purchaseAnalysis, comparisonResult.years(), comparisonResult.crossingYear());
	}

}
