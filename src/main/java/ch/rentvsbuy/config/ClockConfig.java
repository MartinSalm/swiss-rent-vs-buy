package ch.rentvsbuy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class ClockConfig {

	@Bean
	Clock swissClock() {
		return Clock.system(ZoneId.of("Europe/Zurich"));
	}

}
