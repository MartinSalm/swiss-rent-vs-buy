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
class FeeScaleControllerTest extends Specification {

    @Autowired
    MockMvc mockMvc

    def "returns the fee scales of a canton with their source"() {
        when:
        MockHttpServletResponse response = mockMvc.perform(get("/api/fee-scales").param("canton", "ju")).andReturn().response
        List<Map> feeScales = new JsonSlurper().parseText(response.contentAsString) as List<Map>

        then:
        response.status == 200
        feeScales*.code == ["NOTARY_SALE_FEE", "TRANSFER_TAX_CANTONAL"]
        feeScales.every { it.sourceUrl.startsWith("https://") }
    }

    def "returns 404 for an unknown canton"() {
        expect:
        mockMvc.perform(get("/api/fee-scales").param("canton", "XX")).andReturn().response.status == 404
    }

}
