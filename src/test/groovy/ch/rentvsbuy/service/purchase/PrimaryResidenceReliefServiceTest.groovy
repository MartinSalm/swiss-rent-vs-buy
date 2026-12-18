package ch.rentvsbuy.service.purchase

import ch.rentvsbuy.exception.PrimaryResidenceReliefNotFoundException
import ch.rentvsbuy.model.purchase.FeeScale
import ch.rentvsbuy.model.purchase.FeeScaleBand
import ch.rentvsbuy.model.purchase.PrimaryResidenceRelief
import ch.rentvsbuy.model.reference.Parameter
import ch.rentvsbuy.repository.FeeScaleRepository
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class PrimaryResidenceReliefServiceTest extends Specification {

    static final LocalDate TODAY = LocalDate.of(2026, 12, 17)

    ParameterRepository parameterRepository = Stub()
    FeeScaleRepository feeScaleRepository = Stub()
    Clock swissClock = Clock.fixed(Instant.parse("2026-12-17T10:00:00Z"), ZoneId.of("Europe/Zurich"))
    PrimaryResidenceReliefService reliefService = new PrimaryResidenceReliefService(parameterRepository, feeScaleRepository, swissClock)

    def "fixed reduction at #price"() {
        given:
        feeScaleRepository.findApplicable(*_) >> Optional.empty()
        parameterRepository.findApplicable("GE", TODAY) >> [
                parameter("PRIMARY_RESIDENCE_MAX_PRICE", 1_394_928),
                parameter("PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION", 20_924),
                parameter("PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE", 0.5)]

        expect:
        reliefService.findRelief("GE", price) == relief

        where:
        price     || relief
        1_394_928 || new PrimaryResidenceRelief(20_924, 0, 0.5)
        1_394_929 || PrimaryResidenceRelief.NONE
    }

    def "a canton with a base reduction scale exempts part of the price"() {
        given:
        feeScaleRepository.findApplicable("PRIMARY_RESIDENCE_BASE_REDUCTION", "FR", TODAY) >> Optional.of(
                new FeeScale("PRIMARY_RESIDENCE_BASE_REDUCTION", "FR", 0, TODAY, "https://relief.test",
                        [new FeeScaleBand(0, 0, 1), new FeeScaleBand(500_000, 0, 0)]))

        expect:
        reliefService.findRelief("FR", 800_000) == new PrimaryResidenceRelief(0, 500_000, 0)
    }

    def "rejects a canton without relief"() {
        given:
        feeScaleRepository.findApplicable(*_) >> Optional.empty()
        parameterRepository.findApplicable("VD", TODAY) >> []

        when:
        reliefService.findRelief("VD", 1_000_000)

        then:
        thrown(PrimaryResidenceReliefNotFoundException)
    }

    private static Parameter parameter(String code, BigDecimal value) {
        new Parameter(code, value, "CHF", "GE", LocalDate.of(2026, 3, 1), "https://relief.test", "OFFICIAL")
    }

}
