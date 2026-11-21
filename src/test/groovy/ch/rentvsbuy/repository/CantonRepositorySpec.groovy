package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import spock.lang.Specification

@Import(TestcontainersConfiguration)
@SpringBootTest
class CantonRepositorySpec extends Specification {

    @Autowired
    CantonRepository cantonRepository

    def "canton #cantonCode exists: #exists"() {
        expect:
        cantonRepository.existsByCode(cantonCode) == exists

        where:
        cantonCode || exists
        "VD"       || true
        "XX"       || false
    }

}
