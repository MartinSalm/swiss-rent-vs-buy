package ch.rentvsbuy.service

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse
import ch.rentvsbuy.dto.purchase.BankRulesRequest
import ch.rentvsbuy.dto.purchase.CostFactorRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse

import spock.lang.Specification

class PurchaseAnalysisServiceTest extends Specification {

    static final BankRulesRequest DEFAULT_BANK_RULES = new BankRulesRequest(
            0.20, 0.10, 0.666667, 15, 0.05, 0.008, 0.33)

    PurchaseAnalysisService purchaseAnalysisService = new PurchaseAnalysisService()

    def "computes costs, mortgage and checks for a typical Vaud purchase"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, defaultCostFactors()))

        then:
        analysis.costLines()*.amount() == [22_000, 11_000, 1_500, 1_125, 0]
        analysis.totalCosts() == 35_625
        analysis.mortgage() == 750_000
        analysis.annualAmortization() == 5_556
        analysis.annualTheoreticalCost() == 51_056
        check(analysis, "OWN_FUNDS").required() == 235_625
        check(analysis, "OWN_FUNDS").passed()
        check(analysis, "HARD_EQUITY").required() == 100_000
        check(analysis, "HARD_EQUITY").actual() == 200_000
        check(analysis, "INCOME_RATIO").actual() == 0.2553
        check(analysis, "INCOME_RATIO").passed()
        analysis.affordable()
    }

    def "own funds #ownFunds and income #income give mortgage #mortgage, amortization #amortization, affordable #affordable"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(ownFunds, 0, income, defaultCostFactors()))

        then:
        analysis.mortgage() == mortgage
        analysis.annualAmortization() == amortization
        analysis.affordable() == affordable

        where:
        ownFunds  | income  || mortgage | amortization | affordable
        250_000   | 200_000 || 750_000  | 5_556        | true
        1_100_000 | 50_000  || 0        | 0            | true
        250_000   | 100_000 || 750_000  | 5_556        | false
        150_000   | 200_000 || 850_000  | 12_222       | false
    }

    def "enabling notary at #notaryRate and disabling communal tax changes total costs to #totalCosts"() {
        given:
        List<CostFactorRequest> costFactors = [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL_RATE", true, 0.022),
                new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", communalEnabled, 0.011),
                new CostFactorRequest("LAND_REGISTRY_FEE_RATE", true, 0.0015),
                new CostFactorRequest("MORTGAGE_NOTE_FEE_RATE", true, 0.0015),
                new CostFactorRequest("NOTARY_FEE_RATE", notaryRate != null, notaryRate)]

        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactors))

        then:
        analysis.totalCosts() == totalCosts

        where:
        communalEnabled | notaryRate || totalCosts
        true            | 0.003      || 38_625
        false           | null       || 24_625
    }

    private static PurchaseAnalysisRequest input(BigDecimal ownFunds, BigDecimal pillar2Funds, BigDecimal income, List<CostFactorRequest> costFactors) {
        new PurchaseAnalysisRequest(1_000_000, ownFunds, pillar2Funds, income, costFactors, DEFAULT_BANK_RULES)
    }

    private static List<CostFactorRequest> defaultCostFactors() {
        [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL_RATE", true, 0.022),
                new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", true, 0.011),
                new CostFactorRequest("LAND_REGISTRY_FEE_RATE", true, 0.0015),
                new CostFactorRequest("MORTGAGE_NOTE_FEE_RATE", true, 0.0015),
                new CostFactorRequest("NOTARY_FEE_RATE", false, null)]
    }

    private static AffordabilityCheckResponse check(PurchaseAnalysisResponse analysis, String code) {
        analysis.checks().find { it.code() == code }
    }

}
