package ch.rentvsbuy.service.comparison

import ch.rentvsbuy.dto.comparison.AssumptionsRequest
import ch.rentvsbuy.dto.comparison.ComparisonRequest
import ch.rentvsbuy.dto.comparison.ComparisonResponse
import ch.rentvsbuy.dto.purchase.BankRulesRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse
import ch.rentvsbuy.model.comparison.ComparisonInput
import ch.rentvsbuy.model.comparison.ComparisonResult
import ch.rentvsbuy.service.purchase.PurchaseAnalysisService
import spock.lang.Specification

class ComparisonServiceTest extends Specification {

    PurchaseAnalysisService purchaseAnalysisService = Stub()
    ComparisonCalculator comparisonCalculator = Mock()
    ComparisonService comparisonService = new ComparisonService(purchaseAnalysisService, comparisonCalculator)

    def "simulates from the purchase analysis and returns both"() {
        given:
        PurchaseAnalysisRequest purchaseRequest = new PurchaseAnalysisRequest("VD", 1_000_000, 250_000, 50_000, 200_000, [],
                new BankRulesRequest(0.20, 0.10, 0.666667, 15, 0.05, 0.008, 0.33))
        PurchaseAnalysisResponse purchaseAnalysis = new PurchaseAnalysisResponse([], 35_679, 785_679, 7_934, 55_218, [], true)
        purchaseAnalysisService.analyse(purchaseRequest) >> purchaseAnalysis
        ComparisonResult comparisonResult = new ComparisonResult([], 12)
        ComparisonInput simulatedInput = null

        when:
        ComparisonResponse comparison = comparisonService.compare(new ComparisonRequest(purchaseRequest, 2_500, 5_000, 25,
                new AssumptionsRequest(0.02, 0.03, 0.015, 0.07, 0.0125, 0.01)))

        then:
        1 * comparisonCalculator.simulate(_) >> { ComparisonInput input -> simulatedInput = input; comparisonResult }
        simulatedInput.price() == 1_000_000
        simulatedInput.ownFunds() == 250_000
        simulatedInput.pillar2Funds() == 50_000
        simulatedInput.mortgage() == 785_679
        simulatedInput.annualAmortization() == 7_934
        simulatedInput.amortizationTarget() == 666_667
        simulatedInput.purchaseCosts() == 35_679
        simulatedInput.monthlyRent() == 2_500
        simulatedInput.monthlyBudget() == 5_000
        simulatedInput.horizonYears() == 25
        simulatedInput.assumptions().etfReturnRate() == 0.07
        simulatedInput.assumptions().maintenanceRate() == 0.01
        comparison.purchase() == purchaseAnalysis
        comparison.crossingYear() == 12
    }

}
