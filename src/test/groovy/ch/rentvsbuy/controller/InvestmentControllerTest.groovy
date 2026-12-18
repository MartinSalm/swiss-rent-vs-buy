package ch.rentvsbuy.controller

import ch.rentvsbuy.dto.purchase.PurchaseAnalysisRequest
import ch.rentvsbuy.service.investment.InvestmentCalculator
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.mock.web.MockHttpServletResponse
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post

@WebMvcTest(InvestmentController)
@Import(InvestmentCalculator)
class InvestmentControllerTest extends Specification {

    static final BigDecimal MAX_AMOUNT = new BigDecimal(PurchaseAnalysisRequest.MAX_AMOUNT)

    @Autowired
    MockMvc mockMvc

    def "returns #years + 1 yearly rows"() {
        when:
        MockHttpServletResponse response = postProjection(request(years: years))

        then:
        response.status == 200
        Map body = new JsonSlurper().parseText(response.contentAsString) as Map
        body.years.size() == years + 1
        body.years[0] == [year: 0, contributed: 10_000, invested: 10_000]

        where:
        years << [1, 25, 50]
    }

    def "handles maximum amounts over 50 years"() {
        when:
        MockHttpServletResponse response = postProjection(
                request(initialAmount: MAX_AMOUNT, monthlyContribution: MAX_AMOUNT, years: 50))

        then:
        response.status == 200
        new JsonSlurper().parseText(response.contentAsString).years.size() == 51
    }

    def "rejects #description with 400"() {
        expect:
        postProjection(request(overrides)).status == 400

        where:
        description                   | overrides
        "a zero horizon"              | [years: 0]
        "a horizon above 50"          | [years: 51]
        "a negative initial amount"   | [initialAmount: -1]
        "a negative contribution"     | [monthlyContribution: -1]
        "an amount above the maximum" | [initialAmount: MAX_AMOUNT + 1]
        "a missing return rate"       | [annualReturnRate: null]
        "a -100% return"              | [annualReturnRate: -1]
        "a 100% return"               | [annualReturnRate: 1]
    }

    private MockHttpServletResponse postProjection(Map body) {
        mockMvc.perform(post("/api/investment/projection")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonOutput.toJson(body)))
                .andReturn().response
    }

    private static Map request(Map overrides = [:]) {
        [initialAmount: 10_000, monthlyContribution: 500, years: 25, annualReturnRate: 0.05] + overrides
    }

}
