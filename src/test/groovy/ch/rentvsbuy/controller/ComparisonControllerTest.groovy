package ch.rentvsbuy.controller

import ch.rentvsbuy.repository.CantonRepository
import ch.rentvsbuy.service.comparison.ComparisonCalculator
import ch.rentvsbuy.service.comparison.ComparisonService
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

@WebMvcTest(ComparisonController)
@Import([ComparisonService, PurchaseAnalysisService, ComparisonCalculator])
class ComparisonControllerTest extends Specification {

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

    def "returns one year per horizon year plus year 0 for horizon #horizonYears"() {
        when:
        MockHttpServletResponse response = postComparison(request(horizonYears: horizonYears))

        then:
        response.status == 200
        new JsonSlurper().parseText(response.contentAsString).years.size() == horizonYears + 1

        where:
        horizonYears << [1, 25, 50]
    }

    def "rejects #description with 400"() {
        expect:
        postComparison(request(overrides)).status == 400

        where:
        description              | overrides
        "a zero horizon"         | [horizonYears: 0]
        "a horizon above 50"     | [horizonYears: 51]
        "a negative rent"        | [monthlyRent: -1]
        "a negative budget"      | [monthlyBudget: -1]
        "a missing budget"       | [monthlyBudget: null]
        "a 100% mortgage rate"   | [mortgageInterestRate: 1]
        "a -100% home growth"    | [homeGrowthRate: -1]
        "missing assumptions"    | [assumptions: null]
    }

    private MockHttpServletResponse postComparison(Map body) {
        mockMvc.perform(post("/api/comparison")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonOutput.toJson(body)))
                .andReturn().response
    }

    private static Map request(Map overrides = [:]) {
        Map values = [horizonYears: 25, monthlyRent: 2_500, monthlyBudget: 5_000, mortgageInterestRate: 0.02, homeGrowthRate: 0.03] + overrides
        Map assumptions = [mortgageInterestRate: values.mortgageInterestRate, homeGrowthRate: values.homeGrowthRate,
                           rentGrowthRate      : 0.015, etfReturnRate: 0.07, pillar2InterestRate: 0.0125, maintenanceRate: 0.01]
        [
                purchase    : [
                        cantonCode       : "VD",
                        price            : 1_000_000,
                        ownFunds         : 250_000,
                        pillar2Funds     : 0,
                        grossAnnualIncome: 200_000,
                        costFactors      : [[code: "TRANSFER_TAX_CANTONAL_RATE", enabled: true, rate: 0.022, amount: null]],
                        bankRules        : [
                                minOwnFundsRate      : 0.20, minHardEquityRate: 0.10, amortizationTargetLtv: 0.666667,
                                amortizationYears    : 15, notionalInterestRate: 0.05, maintenanceRate: 0.008,
                                maxIncomeRatio       : 0.33]],
                monthlyRent : values.monthlyRent,
                monthlyBudget: values.monthlyBudget,
                horizonYears: values.horizonYears,
                assumptions : overrides.containsKey("assumptions") ? overrides.assumptions : assumptions]
    }

}
