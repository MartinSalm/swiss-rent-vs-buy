package ch.rentvsbuy.controller

import ch.rentvsbuy.TestcontainersConfiguration
import groovy.json.JsonSlurper
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.context.annotation.Import
import org.springframework.mock.web.MockHttpServletResponse
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get

@Import(TestcontainersConfiguration)
@SpringBootTest
@AutoConfigureMockMvc
class ParameterControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    def "GET #query returns #status with #count parameters"() {
        when:
        MockHttpServletResponse response = mockMvc.perform(get("/api/parameters?$query")).andReturn().response

        then:
        response.status == status
        new JsonSlurper().parseText(response.contentAsString).size() == count

        where:
        query                         || status | count
        "canton=VD&date=2026-11-21"   || 200    | 20
        "canton=vd&date=2026-11-21"   || 200    | 20
        "canton=VD&date=2012-01-01"   || 200    | 0
    }

    def "returns 404 for an unknown canton"() {
        expect:
        mockMvc.perform(get("/api/parameters?canton=XX")).andReturn().response.status == 404
    }

    def "returns 404 for a commune outside the canton"() {
        expect:
        mockMvc.perform(get("/api/parameters?canton=VD&commune=999999")).andReturn().response.status == 404
    }

    def "defaults to today when no date is given"() {
        expect:
        mockMvc.perform(get("/api/parameters?canton=VD")).andReturn().response.status == 200
    }

}
