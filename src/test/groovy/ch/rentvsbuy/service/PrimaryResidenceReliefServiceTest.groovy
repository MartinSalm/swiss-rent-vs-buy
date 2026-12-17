package ch.rentvsbuy.service

import ch.rentvsbuy.exception.PrimaryResidenceReliefNotFoundException
import ch.rentvsbuy.model.Parameter
import ch.rentvsbuy.model.PrimaryResidenceRelief
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class PrimaryResidenceReliefServiceTest extends Specification {

    static final LocalDate TODAY = LocalDate.of(2026, 12, 17)

    ParameterRepository parameterRepository = Stub()
    Clock swissClock = Clock.fixed(Instant.parse("2026-12-17T10:00:00Z"), ZoneId.of("Europe/Zurich"))
    PrimaryResidenceReliefService reliefService = new PrimaryResidenceReliefService(parameterRepository, swissClock)

    def "builds the relief from the canton parameters in force"() {
        given:
        parameterRepository.findApplicable("GE", null, TODAY) >> [
                parameter("PRIMARY_RESIDENCE_MAX_PRICE", 1_394_928),
                parameter("PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION", 20_924),
                parameter("PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE", 0.5)]

        expect:
        reliefService.findRelief("GE") == new PrimaryResidenceRelief(1_394_928, 20_924, 0.5)
    }

    def "rejects a canton without relief"() {
        given:
        parameterRepository.findApplicable("VD", null, TODAY) >> []

        when:
        reliefService.findRelief("VD")

        then:
        thrown(PrimaryResidenceReliefNotFoundException)
    }

    private static Parameter parameter(String code, BigDecimal value) {
        new Parameter(code, value, "CHF", "GE", null, LocalDate.of(2026, 3, 1), "https://relief.test", "OFFICIAL")
    }

}
