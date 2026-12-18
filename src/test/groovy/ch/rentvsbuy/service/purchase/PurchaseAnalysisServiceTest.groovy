package ch.rentvsbuy.service.purchase

import ch.rentvsbuy.dto.purchase.AffordabilityCheckResponse
import ch.rentvsbuy.dto.purchase.BankRulesRequest
import ch.rentvsbuy.dto.purchase.CostFactorRequest
import ch.rentvsbuy.dto.purchase.CostLineResponse
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest
import ch.rentvsbuy.dto.purchase.PurchaseAnalysisResponse
import ch.rentvsbuy.exception.CantonNotFoundException
import ch.rentvsbuy.model.purchase.FeeScale
import ch.rentvsbuy.model.purchase.FeeScaleBand
import ch.rentvsbuy.model.purchase.NotaryFee
import ch.rentvsbuy.model.purchase.PrimaryResidenceRelief
import ch.rentvsbuy.repository.CantonRepository
import spock.lang.Specification

import java.time.LocalDate

class PurchaseAnalysisServiceTest extends Specification {

    static final BankRulesRequest DEFAULT_BANK_RULES = new BankRulesRequest(
            0.20, 0.10, 0.666667, 15, 0.05, 0.008, 0.33)

    static final String NOTARY_SOURCE = "https://notary.test"
    static final String SCALE_SOURCE = "https://scale.test"

    NotaryFeeService notaryFeeService = Mock()
    FeeScaleService feeScaleService = Stub() {
        findScale("TRANSFER_TAX_CANTONAL", "VS") >> scale([new FeeScaleBand(0, 0, 0.013)])
        findScale("LAND_REGISTRY_FEE", "VS") >> scale([new FeeScaleBand(0, 0, 0.002)])
    }
    CantonRepository cantonRepository = Stub() {
        existsByCode("VD") >> true
        existsByCode("GE") >> true
        existsByCode("FR") >> true
        existsByCode("VS") >> true
    }
    PrimaryResidenceReliefService primaryResidenceReliefService = Stub() {
        findRelief("GE", _) >> { String cantonCode, BigDecimal price ->
            price <= 1_394_928 ? new PrimaryResidenceRelief(20_924, 0, 0.5) : PrimaryResidenceRelief.NONE
        }
        findRelief("FR", _) >> new PrimaryResidenceRelief(0, 500_000, 0)
    }
    PurchaseAnalysisService purchaseAnalysisService = new PurchaseAnalysisService(
            feeScaleService, notaryFeeService, primaryResidenceReliefService, cantonRepository)

    def "computes costs, mortgage and checks for a typical Vaud purchase"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, defaultCostFactors()))

        then:
        analysis.costLines()*.amount() == [22_000, 11_000, 1_500, 1_179, 0]
        analysis.totalCosts() == 35_679
        analysis.mortgage() == 785_679
        analysis.annualAmortization() == 7_934
        analysis.annualTheoreticalCost() == 55_218
        check(analysis, "OWN_FUNDS").required() == 235_679
        check(analysis, "OWN_FUNDS").passed()
        check(analysis, "HARD_EQUITY").required() == 100_000
        check(analysis, "HARD_EQUITY").actual() == 200_000
        check(analysis, "INCOME_RATIO").actual() == 0.2761
        check(analysis, "INCOME_RATIO").passed()
        analysis.affordable()
    }

    def "purchase costs paid from own funds increase the mortgage"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 0, 200_000, defaultCostFactors()))

        then:
        analysis.mortgage() == 1_000_000 - (250_000 - analysis.totalCosts())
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
        250_000   | 200_000 || 785_679  | 7_934        | true
        1_100_000 | 50_000  || 0        | 0            | true
        250_000   | 100_000 || 785_679  | 7_934        | false
        150_000   | 200_000 || 885_829  | 14_611       | false
    }

    def "disabling communal tax changes total costs to 24_662"() {
        given:
        List<CostFactorRequest> costFactors = defaultCostFactors()
        costFactors[1] = new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", false, 0.011, null)

        expect:
        purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactors)).totalCosts() == 24_662
    }

    def "computes the notary fee from the official tariff when no quote is given"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(input(250_000, 50_000, 200_000, costFactorsWithNotary(true, null)))

        then:
        1 * notaryFeeService.saleFee("VD", 1_000_000) >> new NotaryFee(3_108, NOTARY_SOURCE)
        notaryLine(analysis).amount() == 3_108
        notaryLine(analysis).sourceUrl() == NOTARY_SOURCE
        analysis.totalCosts() == 38_791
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

    def "Geneva purchase at #price with relief #reliefEnabled: lines #amounts, mortgage #mortgage"() {
        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(genevaRequest(price, genevaCostFactors(reliefEnabled)))

        then:
        analysis.costLines()*.amount() == amounts
        analysis.totalCosts() == amounts.sum()
        analysis.mortgage() == mortgage

        where:
        price     | reliefEnabled || amounts                                 | mortgage
        1_000_000 | true          || [30_000, 2_100, 652, 10_470, -26_159]   | 767_063
        1_000_000 | false         || [30_000, 2_100, 675, 10_833, 0]         | 793_607
        1_394_928 | true          || [41_848, 2_929, 1_001, 16_077, -28_963] | 1_177_821
        1_394_929 | true          || [41_848, 2_929, 1_026, 16_478, 0]       | 1_207_211
    }

    def "the relief never exceeds the transfer tax"() {
        given:
        List<CostFactorRequest> costFactors = genevaCostFactors(true)
        costFactors[3] = new CostFactorRequest("MORTGAGE_REGISTRATION_TAX_RATE", false, 0.01365, null)

        expect:
        purchaseAnalysisService.analyse(genevaRequest(500_000, costFactors)).costLines()[4].amount() == -15_000
    }

    def "scale-based costs are computed by the backend, the communal tax as a share of the cantonal tax"() {
        given:
        List<CostFactorRequest> costFactors = [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL", cantonalEnabled, null, null),
                new CostFactorRequest("TRANSFER_TAX_COMMUNAL_SHARE", true, 0.5, null),
                new CostFactorRequest("LAND_REGISTRY_FEE", true, null, null)]

        when:
        PurchaseAnalysisResponse analysis = purchaseAnalysisService.analyse(
                new PurchaseAnalysisRequest("VS", 1_000_000, 250_000, 0, 200_000, costFactors, DEFAULT_BANK_RULES))

        then:
        analysis.costLines()*.amount() == amounts
        analysis.costLines()[2].sourceUrl() == SCALE_SOURCE

        where:
        cantonalEnabled || amounts
        true            || [13_000, 6_500, 2_000]
        false           || [0, 6_500, 2_000]
    }

    def "an exempt part of the price reduces the cantonal and communal transfer tax"() {
        given:
        List<CostFactorRequest> costFactors = [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL_RATE", true, 0.015, null),
                new CostFactorRequest("TRANSFER_TAX_COMMUNAL_RATE", communalEnabled, 0.015, null),
                new CostFactorRequest("PRIMARY_RESIDENCE_RELIEF", true, null, null)]

        expect:
        purchaseAnalysisService.analyse(
                new PurchaseAnalysisRequest("FR", 1_000_000, 250_000, 0, 200_000, costFactors, DEFAULT_BANK_RULES))
                .costLines()[2].amount() == reduction

        where:
        communalEnabled || reduction
        true            || -15_000
        false           || -7_500
    }

    def "rejects an unknown canton"() {
        given:
        PurchaseAnalysisRequest request = new PurchaseAnalysisRequest("XX", 1_000_000, 250_000, 0, 200_000, defaultCostFactors(), DEFAULT_BANK_RULES)

        when:
        purchaseAnalysisService.analyse(request)

        then:
        thrown(CantonNotFoundException)
    }

    private static FeeScale scale(List<FeeScaleBand> bands) {
        new FeeScale("TEST", "VS", 0, LocalDate.of(2026, 1, 1), SCALE_SOURCE, bands)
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

    private static PurchaseAnalysisRequest genevaRequest(BigDecimal price, List<CostFactorRequest> costFactors) {
        new PurchaseAnalysisRequest("GE", price, 250_000, 0, 200_000, costFactors, DEFAULT_BANK_RULES)
    }

    private static List<CostFactorRequest> genevaCostFactors(boolean reliefEnabled) {
        [
                new CostFactorRequest("TRANSFER_TAX_CANTONAL_RATE", true, 0.03, null),
                new CostFactorRequest("LAND_REGISTRY_FEE_RATE", true, 0.0021, null),
                new CostFactorRequest("MORTGAGE_NOTE_FEE_RATE", true, 0.00085, null),
                new CostFactorRequest("MORTGAGE_REGISTRATION_TAX_RATE", true, 0.01365, null),
                new CostFactorRequest("PRIMARY_RESIDENCE_RELIEF", reliefEnabled, null, null)]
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
