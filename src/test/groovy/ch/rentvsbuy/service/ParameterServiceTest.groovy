package ch.rentvsbuy.service

import ch.rentvsbuy.exception.CantonNotFoundException
import ch.rentvsbuy.exception.CommuneNotFoundException
import ch.rentvsbuy.model.Parameter
import ch.rentvsbuy.repository.CantonRepository
import ch.rentvsbuy.repository.CommuneRepository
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
    CommuneRepository communeRepository = Mock()
    Clock swissClock = Clock.fixed(Instant.parse("2026-12-31T23:30:00Z"), SWISS_ZONE)
    ParameterService parameterService = new ParameterService(parameterRepository, cantonRepository, communeRepository, swissClock)

    def "normalises the canton code and uses the given date"() {
        given:
        Parameter parameter = new Parameter("MAINTENANCE_RATE", 0.008, "RATE", null, null, LocalDate.of(2025, 5, 22), "https://example.test", "OFFICIAL")

        when:
        List<Parameter> parameters = parameterService.findApplicable("vd", null, VERIFICATION_DATE)

        then:
        1 * cantonRepository.existsByCode("VD") >> true
        0 * communeRepository._
        1 * parameterRepository.findApplicable("VD", null, VERIFICATION_DATE) >> [parameter]
        parameters == [parameter]
    }

    def "defaults to today in Swiss time"() {
        when:
        parameterService.findApplicable("VD", null, null)

        then:
        1 * cantonRepository.existsByCode("VD") >> true
        1 * parameterRepository.findApplicable("VD", null, LocalDate.of(2027, 1, 1)) >> []
    }

    def "rejects an unknown canton without querying parameters"() {
        when:
        parameterService.findApplicable("XX", null, null)

        then:
        1 * cantonRepository.existsByCode("XX") >> false
        0 * parameterRepository._
        thrown(CantonNotFoundException)
    }

    def "looks up parameters for a commune of the canton"() {
        when:
        parameterService.findApplicable("vd", 5586, VERIFICATION_DATE)

        then:
        1 * cantonRepository.existsByCode("VD") >> true
        1 * communeRepository.existsInCanton(5586, "VD") >> true
        1 * parameterRepository.findApplicable("VD", 5586, VERIFICATION_DATE) >> []
    }

    def "rejects a commune outside the canton without querying parameters"() {
        when:
        parameterService.findApplicable("GE", 5586, VERIFICATION_DATE)

        then:
        1 * cantonRepository.existsByCode("GE") >> true
        1 * communeRepository.existsInCanton(5586, "GE") >> false
        0 * parameterRepository._
        thrown(CommuneNotFoundException)
    }

}
