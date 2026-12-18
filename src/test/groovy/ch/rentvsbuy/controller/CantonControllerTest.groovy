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
                [code: "AG", name: "Aargau"], [code: "AR", name: "Appenzell Ausserrhoden"], [code: "AI", name: "Appenzell Innerrhoden"],
                [code: "BL", name: "Basel-Landschaft"], [code: "BS", name: "Basel-Stadt"], [code: "BE", name: "Bern"],
                [code: "FR", name: "Fribourg"], [code: "GE", name: "Genève"], [code: "GL", name: "Glarus"],
                [code: "GR", name: "Graubünden"], [code: "JU", name: "Jura"], [code: "LU", name: "Luzern"],
                [code: "NE", name: "Neuchâtel"], [code: "NW", name: "Nidwalden"], [code: "OW", name: "Obwalden"],
                [code: "SH", name: "Schaffhausen"], [code: "SZ", name: "Schwyz"], [code: "SO", name: "Solothurn"],
                [code: "SG", name: "St. Gallen"], [code: "TG", name: "Thurgau"], [code: "TI", name: "Ticino"],
                [code: "UR", name: "Uri"], [code: "VS", name: "Valais"], [code: "VD", name: "Vaud"],
                [code: "ZG", name: "Zug"], [code: "ZH", name: "Zürich"]]
    }

}
