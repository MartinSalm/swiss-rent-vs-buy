package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.purchase.FeeScale
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import spock.lang.Specification

import java.time.LocalDate

@Import(TestcontainersConfiguration)
@SpringBootTest
class FeeScaleRepositoryTest extends Specification {

    static final LocalDate VERIFICATION_DATE = LocalDate.of(2026, 11, 29)
    static final LocalDate SEEDING_DATE = LocalDate.of(2026, 12, 18)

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

    def "#cantonCode #scaleCode for #price is #expectedFee"() {
        expect:
        feeScaleRepository.findApplicable(scaleCode, cantonCode, SEEDING_DATE).orElseThrow().feeFor(price) == expectedFee

        where:
        cantonCode | scaleCode                          | price      || expectedFee
        "FR"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_455
        "FR"       | "NOTARY_SALE_FEE"                  | 20_000_000 || 10_000
        "NE"       | "NOTARY_SALE_FEE"                  | 100_000    || 800
        "NE"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_950
        "NE"       | "NOTARY_SALE_FEE"                  | 1_000_001  || 3_100
        "NE"       | "NOTARY_SALE_FEE"                  | 3_200_000  || 6_000
        "NE"       | "NOTARY_SALE_FEE"                  | 9_000_000  || 10_000
        "VS"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 3_875
        "JU"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 3_525
        "JU"       | "NOTARY_SALE_FEE"                  | 20_000_000 || 15_000
        "VS"       | "TRANSFER_TAX_CANTONAL"            | 50_000     || 20
        "VS"       | "TRANSFER_TAX_CANTONAL"            | 500_000    || 5_000
        "VS"       | "TRANSFER_TAX_CANTONAL"            | 1_000_000  || 13_000
        "VS"       | "TRANSFER_TAX_CANTONAL"            | 1_200_000  || 18_000
        "JU"       | "TRANSFER_TAX_CANTONAL"            | 1_000_000  || 25_000
        "JU"       | "TRANSFER_TAX_CANTONAL"            | 1_500_000  || 41_000
        "FR"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 220
        "NE"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 1_360
        "VS"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 2_000
        "VS"       | "LAND_REGISTRY_FEE"                | 3_000_000  || 5_000
        "FR"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 400_000    || 400_000
        "FR"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_000  || 500_000
        "FR"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_001  || 250_000
        "FR"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_500_001  || 0
        "ZH"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 500
        "BE"       | "NOTARY_SALE_FEE"                  | 80_000     || 820
        "BE"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 3_745
        "BE"       | "NOTARY_SALE_FEE"                  | 3_000_000  || 7_695
        "BE"       | "NOTARY_SALE_FEE"                  | 10_000_000 || 16_845
        "BE"       | "NOTARY_SALE_FEE"                  | 25_000_000 || 24_845
        "LU"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_750
        "LU"       | "NOTARY_SALE_FEE"                  | 12_000_000 || 15_750
        "BS"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_250
        "BL"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 650
        "SG"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_000
        "SG"       | "NOTARY_SALE_FEE"                  | 20_000_000 || 10_000
        "AG"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 3_200
        "AG"       | "NOTARY_SALE_FEE"                  | 20_000_000 || 20_000
        "TI"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 3_875
        "BE"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 320
        "BL"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 600
        "SG"       | "LAND_REGISTRY_FEE"                | 3_000_000  || 4_500
        "TI"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 11_000
        "TI"       | "LAND_REGISTRY_FEE"                | 3_000_000  || 39_000
        "BE"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_000  || 800_000
        "BS"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_000  || 500_000
        "BL"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_000  || 1_000_000
        "AI"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_000
        "AR"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 500
        "AR"       | "NOTARY_SALE_FEE"                  | 5_000_000  || 2_000
        "GL"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_700
        "GR"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_000
        "NW"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_850
        "OW"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 950
        "SH"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_000
        "SO"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_400
        "SO"       | "NOTARY_SALE_FEE"                  | 3_000_000  || 3_200
        "SZ"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 900
        "SZ"       | "NOTARY_SALE_FEE"                  | 30_000_000 || 13_500
        "TG"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 1_000
        "TG"       | "NOTARY_SALE_FEE"                  | 6_000_000  || 5_000
        "UR"       | "NOTARY_SALE_FEE"                  | 250_000    || 750
        "UR"       | "NOTARY_SALE_FEE"                  | 280_000    || 750
        "UR"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_500
        "UR"       | "NOTARY_SALE_FEE"                  | 1_100_000  || 2_500
        "UR"       | "NOTARY_SALE_FEE"                  | 2_000_000  || 4_000
        "UR"       | "NOTARY_SALE_FEE"                  | 6_000_000  || 10_000
        "ZG"       | "NOTARY_SALE_FEE"                  | 1_000_000  || 2_100
        "AR"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 500
        "GR"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 1_000
        "NW"       | "LAND_REGISTRY_FEE"                | 20_000_000 || 8_000
        "OW"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 750
        "OW"       | "LAND_REGISTRY_FEE"                | 20_000_000 || 7_500
        "SO"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 700
        "SZ"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 400
        "TG"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 4_000
        "UR"       | "LAND_REGISTRY_FEE"                | 6_000_000  || 10_000
        "ZG"       | "LAND_REGISTRY_FEE"                | 1_000_000  || 720
        "SO"       | "PRIMARY_RESIDENCE_BASE_REDUCTION" | 1_000_000  || 1_000_000
    }

    def "lists the scales in force of a canton"() {
        expect:
        feeScaleRepository.findAllApplicable("VS", SEEDING_DATE)*.code() ==
                ["LAND_REGISTRY_FEE", "NOTARY_SALE_FEE", "TRANSFER_TAX_CANTONAL"]
    }

    def "returns nothing for an unknown canton"() {
        expect:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "XX", VERIFICATION_DATE).isEmpty()
    }

    def "returns nothing before the scale took effect"() {
        expect:
        feeScaleRepository.findApplicable("NOTARY_SALE_FEE", "VD", LocalDate.of(2016, 2, 29)).isEmpty()
    }

}
