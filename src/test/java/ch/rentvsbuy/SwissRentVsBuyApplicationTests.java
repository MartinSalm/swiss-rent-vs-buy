package ch.rentvsbuy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class SwissRentVsBuyApplicationTests {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
	}

	@Test
	void flywayCreatesAllSwissCantons() {
		Integer cantonCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM canton", Integer.class);

		assertThat(cantonCount).isEqualTo(26);
	}

}
