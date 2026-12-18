package ch.rentvsbuy.controller

import ch.rentvsbuy.importer.freshness.DataFreshness
import ch.rentvsbuy.importer.freshness.DataFreshnessService
import groovy.json.JsonSlurper
import org.spockframework.spring.SpringBean
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.mock.web.MockHttpServletResponse
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import java.time.YearMonth

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get

@WebMvcTest(DataFreshnessController)
class DataFreshnessControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    @SpringBean
    DataFreshnessService dataFreshnessService = Stub()

    def "answers #httpStatus when data is #status"() {
        given:
        dataFreshnessService.check() >> new DataFreshness(status, "SNB_ZIKREPRO_M_10", YearMonth.of(2026, 10), null, "SUCCESS")

        when:
        MockHttpServletResponse response = mockMvc.perform(get("/api/data-freshness")).andReturn().response
        Map body = new JsonSlurper().parseText(response.contentAsString) as Map

        then:
        response.status == httpStatus
        body.status == status
        body.latestObservation == "2026-10"
        !body.containsKey("fresh")

        where:
        status  || httpStatus
        "FRESH" || 200
        "STALE" || 503
    }

}
