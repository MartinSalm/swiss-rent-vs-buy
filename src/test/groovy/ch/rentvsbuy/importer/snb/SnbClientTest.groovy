package ch.rentvsbuy.importer.snb

import org.springframework.http.MediaType
import org.springframework.test.web.client.MockRestServiceServer
import org.springframework.web.client.RestClient
import spock.lang.Specification

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import static org.springframework.http.HttpMethod.GET

class SnbClientTest extends Specification {

    RestClient.Builder restClientBuilder = RestClient.builder()
    MockRestServiceServer snbServer = MockRestServiceServer.bindTo(restClientBuilder).build()
    SnbClient snbClient = new SnbClient(restClientBuilder, "https://data.snb.ch")

    def "reads the edition from the cube's last update"() {
        given:
        snbServer.expect(requestTo("https://data.snb.ch/api/cube/zikrepro/lastUpdate"))
                .andExpect(method(GET))
                .andRespond(withSuccess('{"editionDate":"20261201_1430","publicSinceDate":"20261201_1430"}',
                        MediaType.APPLICATION_JSON))

        expect:
        snbClient.fetchMortgageRateEdition() == "20261201_1430"
        snbServer.verify()
    }

    def "downloads the full 10-year mortgage rate history as CSV"() {
        given:
        snbServer.expect(requestTo("https://data.snb.ch/api/cube/zikrepro/data/csv/en?dimSel=D0(M),D1(10)&fromDate=1900-01"))
                .andExpect(method(GET))
                .andRespond(withSuccess('"Date";"D0";"D1";"Value"', MediaType.parseMediaType("text/csv")))

        expect:
        snbClient.fetchMortgageRateCsv() == '"Date";"D0";"D1";"Value"'
        snbServer.verify()
    }

}
