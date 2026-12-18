package ch.rentvsbuy.importer.freshness

import ch.rentvsbuy.TestcontainersConfiguration
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.context.annotation.Import
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get

@Import(TestcontainersConfiguration)
@SpringBootTest
@AutoConfigureMockMvc
class StaleDataHealthTest extends Specification {

    @Autowired
    MockMvc mockMvc

    def "stale data leaves actuator health UP"() {
        expect:
        mockMvc.perform(get("/api/data-freshness")).andReturn().response.status == 503
        mockMvc.perform(get("/actuator/health")).andReturn().response.status == 200
    }

}
