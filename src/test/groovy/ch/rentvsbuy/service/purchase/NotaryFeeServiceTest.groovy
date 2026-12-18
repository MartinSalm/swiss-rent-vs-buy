package ch.rentvsbuy.service.purchase

import ch.rentvsbuy.model.purchase.FeeScale
import ch.rentvsbuy.model.purchase.FeeScaleBand
import ch.rentvsbuy.model.purchase.NotaryFee
import ch.rentvsbuy.model.reference.Parameter
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class NotaryFeeServiceTest extends Specification {

    static final LocalDate TODAY = LocalDate.of(2026, 11, 29)
    static final String SCALE_SOURCE = "https://notary.test"

    FeeScaleService feeScaleService = Stub()
    ParameterRepository parameterRepository = Stub()
    Clock swissClock = Clock.fixed(Instant.parse("2026-11-29T10:00:00Z"), ZoneId.of("Europe/Zurich"))
    NotaryFeeService notaryFeeService = new NotaryFeeService(feeScaleService, parameterRepository, swissClock)

    def "adds VAT to the scale fee and rounds to francs"() {
        given:
        feeScaleService.findScale("NOTARY_SALE_FEE", "VD") >> singleBandScale(0.002875)
        parameterRepository.findApplicable("VD", TODAY) >> [vatRate(0.081)]

        when:
        NotaryFee notaryFee = notaryFeeService.saleFee("VD", 1_000_000)

        then:
        notaryFee.amount() == 3_108
        notaryFee.sourceUrl() == SCALE_SOURCE
    }

    def "fails loudly when the VAT rate is missing"() {
        given:
        feeScaleService.findScale("NOTARY_SALE_FEE", "VD") >> singleBandScale(0.002875)
        parameterRepository.findApplicable("VD", TODAY) >> []

        when:
        notaryFeeService.saleFee("VD", 1_000_000)

        then:
        IllegalStateException missingVat = thrown()
        missingVat.message == "Missing parameter VAT_RATE"
    }

    private static FeeScale singleBandScale(BigDecimal rate) {
        new FeeScale("NOTARY_SALE_FEE", "VD", 300, LocalDate.of(2016, 3, 1), SCALE_SOURCE, [new FeeScaleBand(0, 0, rate)])
    }

    private static Parameter vatRate(BigDecimal rate) {
        new Parameter("VAT_RATE", rate, "RATE", null, LocalDate.of(2024, 1, 1), "https://vat.test", "OFFICIAL")
    }

}
