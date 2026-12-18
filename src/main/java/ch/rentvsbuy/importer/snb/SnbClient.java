package ch.rentvsbuy.importer.snb;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
public class SnbClient {

	private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(5);
	private static final Duration READ_TIMEOUT = Duration.ofSeconds(30);
	private static final String LAST_UPDATE_PATH = "/api/cube/zikrepro/lastUpdate";
	private static final String MORTGAGE_RATE_CSV_PATH = "/api/cube/zikrepro/data/csv/en?dimSel=D0(M),D1(10)&fromDate=1900-01";

	private final RestClient restClient;

	@Autowired
	public SnbClient(@Value("${snb.api.base-url}") String baseUrl) {
		this(RestClient.builder().requestFactory(requestFactoryWithTimeouts()), baseUrl);
	}

	SnbClient(RestClient.Builder restClientBuilder, String baseUrl) {
		this.restClient = restClientBuilder.baseUrl(baseUrl).build();
	}

	public String fetchMortgageRateEdition() {
		SnbLastUpdate lastUpdate = restClient.get().uri(LAST_UPDATE_PATH).retrieve().body(SnbLastUpdate.class);
		if (lastUpdate == null || lastUpdate.publicSinceDate() == null) {
			throw new IllegalStateException("SNB lastUpdate response has no publicSinceDate");
		}
		return lastUpdate.publicSinceDate();
	}

	public String fetchMortgageRateCsv() {
		return restClient.get().uri(MORTGAGE_RATE_CSV_PATH).retrieve().body(String.class);
	}

	private static SimpleClientHttpRequestFactory requestFactoryWithTimeouts() {
		SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
		requestFactory.setConnectTimeout(CONNECT_TIMEOUT);
		requestFactory.setReadTimeout(READ_TIMEOUT);
		return requestFactory;
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	record SnbLastUpdate(String publicSinceDate) {
	}

}
