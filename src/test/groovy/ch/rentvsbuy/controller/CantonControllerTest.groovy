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

import java.nio.charset.StandardCharsets

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get

@Import(TestcontainersConfiguration)
@SpringBootTest
@AutoConfigureMockMvc
class CantonControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    def "returns the supported cantons"() {
        when:
        MockHttpServletResponse response = mockMvc.perform(get("/api/cantons")).andReturn().response

        then:
        response.status == 200
        new JsonSlurper().parseText(response.getContentAsString(StandardCharsets.UTF_8)) == [
                [code: "FR", name: "Fribourg"], [code: "GE", name: "Genève"], [code: "JU", name: "Jura"],
                [code: "NE", name: "Neuchâtel"], [code: "VS", name: "Valais"], [code: "VD", name: "Vaud"]]
    }

}
