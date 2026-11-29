package ch.rentvsbuy.service

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse
import ch.rentvsbuy.dto.purchase.BankRulesRequest
import ch.rentvsbuy.dto.purchase.CostFactorRequest
import ch.rentvsbuy.dto.purchase.CostLineResponse
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse
import ch.rentvsbuy.exception.CantonNotFoundException
import ch.rentvsbuy.model.NotaryFee
import ch.rentvsbuy.repository.CantonRepository

import spock.lang.Specification

class PurchaseAnalysisServiceTest extends Specification {

    static final BankRulesRequest DEFAULT_BANK_RULES = new BankRulesRequest(
            0.20, 0.10, 0.666667, 15, 0.05, 0.008, 0.33)

    static final String NOTARY_SOURCE = "https://notary.test"

    NotaryFeeService notaryFeeService = Mock()
    CantonRepository cantonRepository = Stub() {
        existsByCode("VD") >> true
    }
    PurchaseAnalysisService purchaseAnalysisService = new PurchaseAnalysisService(notaryFeeService, cantonRepository)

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

    def "disabling communal tax changes total costs to 24_625"() {
        given:
        List<CostFactorRequest> costFactors = defaultCostFactors()
        costFactors[1] = new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", false, 0.011, null)

        expect:
        purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactors)).totalCosts() == 24_625
    }

    def "computes the notary fee from the official tariff when no quote is given"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactorsWithNotary(true, null)))

        then:
        1 * notaryFeeService.saleFee("VD", 1_000_000) >> new NotaryFee(3_108, NOTARY_SOURCE)
        notaryLine(analysis).amount() == 3_108
        notaryLine(analysis).sourceUrl() == NOTARY_SOURCE
        analysis.totalCosts() == 38_733
    }

    def "uses the notary quote #quote without computing the tariff"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactorsWithNotary(true, quote)))

        then:
        0 * notaryFeeService._
        notaryLine(analysis).amount() == quote
        notaryLine(analysis).sourceUrl() == null

        where:
        quote << [4_000, 0]
    }

    def "ignores a disabled notary line"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactorsWithNotary(false, null)))

        then:
        0 * notaryFeeService._
        notaryLine(analysis).amount() == 0
    }

    def "rejects an unknown canton"() {
        given:
        PurchaseAnalysisRequest request = new PurchaseAnalysisRequest("XX", 1_000_000, 250_000, 0, 200_000, defaultCostFactors(), DEFAULT_BANK_RULES)

        when:
        purchaseAnalysisService.analyse(request)

        then:
        thrown(CantonNotFoundException)
    }

    private static List<CostFactorRequest> costFactorsWithNotary(boolean enabled, BigDecimal quote) {
        List<CostFactorRequest> costFactors = defaultCostFactors()
        costFactors[4] = new CostFactorRequest("NOTARY_FEE", enabled, null, quote)
        costFactors
    }

    private static CostLineResponse notaryLine(PurchaseAnalysisResponse analysis) {
        analysis.costLines().find { it.code() == "NOTARY_FEE" }
    }

    private static PurchaseAnalysisRequest input(BigDecimal ownFunds, BigDecimal pillar2Funds, BigDecimal income, List<CostFactorRequest> costFactors) {
        new PurchaseAnalysisRequest("VD", 1_000_000, ownFunds, pillar2Funds, income, costFactors, DEFAULT_BANK_RULES)
    }

    private static List<CostFactorRequest> defaultCostFactors() {
        [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL_RATE", true, 0.022, null),
                new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", true, 0.011, null),
                new CostFactorRequest("LAND_REGISTRY_FEE_RATE", true, 0.0015, null),
                new CostFactorRequest("MORTGAGE_NOTE_FEE_RATE", true, 0.0015, null),
                new CostFactorRequest("NOTARY_FEE", false, null, null)]
    }

    private static AffordabilityCheckResponse check(PurchaseAnalysisResponse analysis, String code) {
        analysis.checks().find { it.code() == code }
    }

}
