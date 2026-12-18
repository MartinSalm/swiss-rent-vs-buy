package ch.rentvsbuy.service.reference

import ch.rentvsbuy.exception.CantonNotFoundException
import ch.rentvsbuy.model.reference.Parameter
import ch.rentvsbuy.repository.CantonRepository
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class ParameterServiceTest extends Specification {

    static final ZoneId SWISS_ZONE = ZoneId.of("Europe/Zurich")
    static final LocalDate VERIFICATION_DATE = LocalDate.of(2026, 11, 21)

    ParameterRepository parameterRepository = Mock()
    CantonRepository cantonRepository = Mock()
    Clock swissClock = Clock.fixed(Instant.parse("2026-12-31T23:30:00Z"), SWISS_ZONE)
    ParameterService parameterService = new ParameterService(parameterRepository, cantonRepository, swissClock)

    def "normalises the canton code and uses the given date"() {
        given:
        Parameter parameter = new Parameter("MAINTENANCE_RATE", 0.008, "RATE", null, LocalDate.of(2025, 5, 22), "https://example.test", "OFFICIAL")

        when:
        List<Parameter> parameters = parameterService.findApplicable("vd", VERIFICATION_DATE)

        then:
        1 * cantonRepository.existsByCode("VD") >> true
        1 * parameterRepository.findApplicable("VD", VERIFICATION_DATE) >> [parameter]
        parameters == [parameter]
    }

    def "defaults to today in Swiss time"() {
        when:
        parameterService.findApplicable("VD", null)

        then:
        1 * cantonRepository.existsByCode("VD") >> true
        1 * parameterRepository.findApplicable("VD", LocalDate.of(2027, 1, 1)) >> []
    }

    def "rejects an unknown canton without querying parameters"() {
        when:
        parameterService.findApplicable("XX", null)

        then:
        1 * cantonRepository.existsByCode("XX") >> false
        0 * parameterRepository._
        thrown(CantonNotFoundException)
    }

}
