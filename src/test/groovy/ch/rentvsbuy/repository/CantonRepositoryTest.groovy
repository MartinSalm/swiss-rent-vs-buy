package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.Canton
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import spock.lang.Specification

@Import(TestcontainersConfiguration)
@SpringBootTest
class CantonRepositoryTest extends Specification {

    @Autowired
    CantonRepository cantonRepository

    def "lists only the cantons that have communes"() {
        expect:
        cantonRepository.findWithCommunes() == [new Canton("GE", "Genève"), new Canton("VD", "Vaud")]
    }

    def "canton #cantonCode exists: #exists"() {
        expect:
        cantonRepository.existsByCode(cantonCode) == exists

        where:
        cantonCode || exists
        "VD"       || true
        "XX"       || false
    }

}
