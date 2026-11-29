package ch.rentvsbuy.service

import ch.rentvsbuy.exception.FeeScaleNotFoundException
import ch.rentvsbuy.model.FeeScale
import ch.rentvsbuy.model.FeeScaleBand
import ch.rentvsbuy.model.NotaryFee
import ch.rentvsbuy.model.Parameter
import ch.rentvsbuy.repository.FeeScaleRepository
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class NotaryFeeServiceTest extends Specification {

    static final LocalDate TODAY = LocalDate.of(2026, 11, 29)
    static final String SCALE_SOURCE = "https://notary.test"

    FeeScaleRepository feeScaleRepository = Stub()
    ParameterRepository parameterRepository = Stub()
    Clock swissClock = Clock.fixed(Instant.parse("2026-11-29T10:00:00Z"), ZoneId.of("Europe/Zurich"))
    NotaryFeeService notaryFeeService = new NotaryFeeService(feeScaleRepository, parameterRepository, swissClock)

    def "adds VAT to the scale fee and rounds to francs"() {
        given:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "VD", TODAY) >> Optional.of(singleBandScale(0.002875))
        parameterRepository.findApplicable("VD", null, TODAY) >> [vatRate(0.081)]

        when:
        NotaryFee notaryFee = notaryFeeService.saleFee("VD", 1_000_000)

        then:
        notaryFee.amount() == 3_108
        notaryFee.sourceUrl() == SCALE_SOURCE
    }

    def "rejects a canton without notary scale"() {
        given:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "GE", TODAY) >> Optional.empty()

        when:
        notaryFeeService.saleFee("GE", 1_000_000)

        then:
        thrown(FeeScaleNotFoundException)
    }

    def "fails loudly when the VAT rate is missing"() {
        given:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "VD", TODAY) >> Optional.of(singleBandScale(0.002875))
        parameterRepository.findApplicable("VD", null, TODAY) >> []

        when:
        notaryFeeService.saleFee("VD", 1_000_000)

        then:
        IllegalStateException missingVat = thrown()
        missingVat.message == "Missing parameter VAT_RATE"
    }

    private static FeeScale singleBandScale(BigDecimal rate) {
        new FeeScale("NOTARY_SALE_FEE", "VD", 300, LocalDate.of(2016, 3, 1), SCALE_SOURCE, [new FeeScaleBand(0, rate)])
    }

    private static Parameter vatRate(BigDecimal rate) {
        new Parameter("VAT_RATE", rate, "RATE", null, null, LocalDate.of(2024, 1, 1), "https://vat.test", "OFFICIAL")
    }

}
