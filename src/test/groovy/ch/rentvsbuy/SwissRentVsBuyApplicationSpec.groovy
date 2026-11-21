package ch.rentvsbuy

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import spock.lang.Specification

@Import(TestcontainersConfiguration)
@SpringBootTest
class SwissRentVsBuyApplicationSpec extends Specification {

    @Autowired
    JdbcTemplate jdbcTemplate

    def "context loads"() {
        expect:
        jdbcTemplate != null
    }

    def "flyway creates all Swiss cantons"() {
        expect:
        jdbcTemplate.queryForObject("SELECT COUNT(*) FROM canton", Integer) == 26
    }

}
