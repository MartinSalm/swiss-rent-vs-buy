package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.FeeScale
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import spock.lang.Specification

import java.time.LocalDate

@Import(TestcontainersConfiguration)
@SpringBootTest
class FeeScaleRepositoryTest extends Specification {

    static final LocalDate VERIFICATION_DATE = LocalDate.of(2026, 11, 29)

    @Autowired
    FeeScaleRepository feeScaleRepository

    def "returns the Vaud notary scale in force"() {
        when:
        FeeScale scale = feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "VD", VERIFICATION_DATE).orElseThrow()

        then:
        scale.bands().size() == 9
        scale.minimumFee() == 300
        scale.effectiveFrom() == LocalDate.of(2016, 3, 1)
        scale.sourceUrl().startsWith("https://")
        scale.feeFor(1_000_000) == 2_875
    }

    def "Geneva notary fee for #price is #expectedFee"() {
        expect:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "GE", VERIFICATION_DATE).orElseThrow().feeFor(price) == expectedFee

        where:
        price      || expectedFee
        10_000     || 200
        200_000    || 1_400
        1_000_000  || 5_200
        2_000_000  || 8_450
        25_000_000 || 31_450
    }

    def "returns nothing for a canton without scale"() {
        expect:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "JU", VERIFICATION_DATE).isEmpty()
    }

    def "returns nothing before the scale took effect"() {
        expect:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "VD", LocalDate.of(2016, 2, 29)).isEmpty()
    }

}
