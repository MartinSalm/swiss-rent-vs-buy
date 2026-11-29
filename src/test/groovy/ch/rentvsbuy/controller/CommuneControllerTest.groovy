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
class CommuneControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    def "returns the communes of a canton as a JSON array"() {
        when:
        MockHttpServletResponse response = mockMvc.perform(get("/api/communes?canton=vd")).andReturn().response

        then:
        response.status == 200
        new JsonSlurper().parseText(response.contentAsString) instanceof List
    }

    def "returns 404 for an unknown canton"() {
        expect:
        mockMvc.perform(get("/api/communes?canton=XX")).andReturn().response.status == 404
    }

}
