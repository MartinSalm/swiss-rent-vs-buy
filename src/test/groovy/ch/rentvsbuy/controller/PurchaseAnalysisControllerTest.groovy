package ch.rentvsbuy.controller

import ch.rentvsbuy.repository.CantonRepository
import ch.rentvsbuy.service.purchase.FeeScaleService
import ch.rentvsbuy.service.purchase.NotaryFeeService
import ch.rentvsbuy.service.purchase.PrimaryResidenceReliefService
import ch.rentvsbuy.service.purchase.PurchaseAnalysisService
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import org.spockframework.spring.SpringBean
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.mock.web.MockHttpServletResponse
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post

@WebMvcTest(PurchaseAnalysisController)
@Import(PurchaseAnalysisService)
class PurchaseAnalysisControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    @SpringBean
    FeeScaleService feeScaleService = Stub()

    @SpringBean
    NotaryFeeService notaryFeeService = Stub()

    @SpringBean
    PrimaryResidenceReliefService primaryResidenceReliefService = Stub()

    @SpringBean
    CantonRepository cantonRepository = Stub() {
        existsByCode("VD") >> true
    }

    def "returns the analysis for a valid request"() {
        when:
        MockHttpServletResponse response = postAnalysis(request())

        then:
        response.status == 200
        new JsonSlurper().parseText(response.contentAsString).totalCosts == 35_679
    }

    def "rejects #description with 400"() {
        expect:
        postAnalysis(request(overrides)).status == 400

        where:
        description               | overrides
        "a zero price"            | [price: 0]
        "pillar 2 above own funds"| [pillar2Funds: 300_000]
        "a negative rate"         | [cantonalRate: -0.022]
        "a missing bank rule"     | [maxIncomeRatio: null]
        "a huge price"            | [price: new BigDecimal("1e100000000")]
        "a rate above 100%"       | [cantonalRate: 1.5]
        "an enabled empty rate"   | [cantonalRate: null]
        "a missing canton"        | [cantonCode: null]
        "a negative notary quote" | [notaryAmount: -1]
    }

    private MockHttpServletResponse postAnalysis(Map body) {
        mockMvc.perform(post("/api/purchase-analysis")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonOutput.toJson(body)))
                .andReturn().response
    }

    private static Map request(Map overrides = [:]) {
        Map values = [cantonCode: "VD", price: 1_000_000, pillar2Funds: 50_000, cantonalRate: 0.022, maxIncomeRatio: 0.33, notaryAmount: 0] + overrides
        [
                cantonCode       : values.cantonCode,
                price            : values.price,
                ownFunds         : 250_000,
                pillar2Funds     : values.pillar2Funds,
                grossAnnualIncome: 200_000,
                costFactors      : [
                        [code: "TRANSFER_TAX_CANTONAL_RATE", enabled: true, rate: values.cantonalRate],
                        [code: "TRANSFER_TAX_COMMUNAL_RATE", enabled: true, rate: 0.011],
                        [code: "LAND_REGISTRY_FEE_RATE", enabled: true, rate: 0.0015],
                        [code: "MORTGAGE_NOTE_FEE_RATE", enabled: true, rate: 0.0015],
                        [code: "NOTARY_FEE", enabled: true, rate: null, amount: values.notaryAmount]],
                bankRules        : [
                        minOwnFundsRate      : 0.20, minHardEquityRate: 0.10, amortizationTargetLtv: 0.666667,
                        amortizationYears    : 15, notionalInterestRate: 0.05, maintenanceRate: 0.008,
                        maxIncomeRatio       : values.maxIncomeRatio]]
    }

}
