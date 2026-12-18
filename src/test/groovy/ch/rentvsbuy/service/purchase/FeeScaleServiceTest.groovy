package ch.rentvsbuy.service.purchase

import ch.rentvsbuy.exception.CantonNotFoundException
import ch.rentvsbuy.exception.FeeScaleNotFoundException
import ch.rentvsbuy.model.purchase.FeeScale
import ch.rentvsbuy.model.purchase.FeeScaleBand
import ch.rentvsbuy.repository.CantonRepository
import ch.rentvsbuy.repository.FeeScaleRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class FeeScaleServiceTest extends Specification {

    static final LocalDate TODAY = LocalDate.of(2026, 12, 17)
    static final FeeScale SCALE = new FeeScale("LAND_REGISTRY_FEE", "VS", 100, TODAY, "https://scale.test",
            [new FeeScaleBand(0, 0, 0.002)])

    FeeScaleRepository feeScaleRepository = Stub() {
        findApplicable("LAND_REGISTRY_FEE", "VS", TODAY) >> Optional.of(SCALE)
        findApplicable("LAND_REGISTRY_FEE", "VD", TODAY) >> Optional.empty()
        findAllApplicable("VS", TODAY) >> [SCALE]
    }
    CantonRepository cantonRepository = Stub() {
        existsByCode("VS") >> true
    }
    Clock swissClock = Clock.fixed(Instant.parse("2026-12-17T10:00:00Z"), ZoneId.of("Europe/Zurich"))
    FeeScaleService feeScaleService = new FeeScaleService(feeScaleRepository, cantonRepository, swissClock)

    def "finds the scales in force today"() {
        expect:
        feeScaleService.findScale("LAND_REGISTRY_FEE", "VS") == SCALE
        feeScaleService.findByCanton("vs") == [SCALE]
    }

    def "rejects a canton without the scale"() {
        when:
        feeScaleService.findScale("LAND_REGISTRY_FEE", "VD")

        then:
        thrown(FeeScaleNotFoundException)
    }

    def "rejects an unknown canton"() {
        when:
        feeScaleService.findByCanton("XX")

        then:
        thrown(CantonNotFoundException)
    }

}
