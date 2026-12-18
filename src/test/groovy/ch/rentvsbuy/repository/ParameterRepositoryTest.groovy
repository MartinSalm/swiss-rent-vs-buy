package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.reference.Parameter
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.transaction.annotation.Transactional
import spock.lang.Specification

import java.time.LocalDate

@Import(TestcontainersConfiguration)
@SpringBootTest
@Transactional
class ParameterRepositoryTest extends Specification {

    static final LocalDate VERIFICATION_DATE = LocalDate.of(2026, 11, 21)
    static final LocalDate SEEDING_DATE = LocalDate.of(2026, 12, 18)

    @Autowired
    ParameterRepository parameterRepository

    @Autowired
    JdbcTemplate jdbcTemplate

    def "returns national and Vaud parameters in force"() {
        when:
        List<Parameter> parameters = parameterRepository.findApplicable("VD", VERIFICATION_DATE)
        Map<String, BigDecimal> valuesByCode = parameters.collectEntries { [it.code(), it.value()] }

        then:
        valuesByCode.keySet() == [
                "AMORTIZATION_TARGET_LTV", "AMORTIZATION_YEARS", "LAND_REGISTRY_FEE_RATE",
                "MAINTENANCE_RATE", "MAX_INCOME_RATIO", "MIN_HARD_EQUITY_RATE", "MIN_OWN_FUNDS_RATE",
                "MORTGAGE_NOTE_FEE_RATE", "NOTIONAL_INTEREST_RATE", "TRANSFER_TAX_CANTONAL_RATE",
                "TRANSFER_TAX_COMMUNAL_RATE", "VAT_RATE", "MORTGAGE_INTEREST_RATE", "HOME_PRICE_GROWTH_RATE",
                "RENT_GROWTH_RATE", "ETF_RETURN_RATE", "PILLAR2_INTEREST_RATE", "MARKET_PRICE_PER_M2",
                "MARKET_RENT_PER_M2_MONTHLY", "SP500_RETURN_RATE"] as Set
        valuesByCode["TRANSFER_TAX_CANTONAL_RATE"] == 0.022
        valuesByCode["MAINTENANCE_RATE"] == 0.008
        parameters.every { it.sourceUrl().startsWith("https://") }
    }

    def "returns nothing before any effective date"() {
        expect:
        parameterRepository.findApplicable("VD", LocalDate.of(2012, 1, 1)).isEmpty()
    }

    def "picks the latest version in force"() {
        given:
        jdbcTemplate.update("""
                INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url)
                VALUES ('NOTIONAL_INTEREST_RATE', NULL, 0.045, 'RATE', DATE '2027-01-01', 'https://example.test')
                """)

        expect:
        notionalRateOn(VERIFICATION_DATE) == 0.05
        notionalRateOn(LocalDate.of(2027, 1, 1)) == 0.045
    }

    def "prefers the cantonal row when national and cantonal versions share a date"() {
        given:
        jdbcTemplate.update("""
                INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
                ('TEST_RATE', NULL, 0.1, 'RATE', DATE '2026-01-01', 'https://example.test'),
                ('TEST_RATE', 'VD', 0.2, 'RATE', DATE '2026-01-01', 'https://example.test')
                """)

        expect:
        parameterRepository.findApplicable("VD", VERIFICATION_DATE).find { it.code() == "TEST_RATE" }.value() == 0.2
    }

    def "returns only national parameters for an unknown canton"() {
        when:
        List<Parameter> parameters = parameterRepository.findApplicable("XX", VERIFICATION_DATE)

        then:
        parameters.size() == 14
        parameters.every { it.cantonCode() == null }
    }

    def "returns the Geneva purchase costs without a communal transfer tax"() {
        when:
        Map<String, BigDecimal> valuesByCode = parameterRepository.findApplicable("GE", SEEDING_DATE)
                .collectEntries { [it.code(), it.value()] }

        then:
        valuesByCode["TRANSFER_TAX_CANTONAL_RATE"] == 0.03
        valuesByCode["LAND_REGISTRY_FEE_RATE"] == 0.0021
        valuesByCode["MORTGAGE_NOTE_FEE_RATE"] == 0.00085
        valuesByCode["MORTGAGE_REGISTRATION_TAX_RATE"] == 0.01365
        valuesByCode["PRIMARY_RESIDENCE_MAX_PRICE"] == 1_394_928
        valuesByCode["PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION"] == 20_924
        valuesByCode["PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE"] == 0.5
        !valuesByCode.containsKey("TRANSFER_TAX_COMMUNAL_RATE")
    }

    def "#cantonCode uses rent #rent and price #price per m2"() {
        when:
        Map<String, BigDecimal> valuesByCode = parameterRepository.findApplicable(cantonCode, SEEDING_DATE)
                .collectEntries { [it.code(), it.value()] }

        then:
        valuesByCode["MARKET_RENT_PER_M2_MONTHLY"] == rent
        valuesByCode["MARKET_PRICE_PER_M2"] == price

        where:
        cantonCode || rent  | price
        "GE"       || 25.40 | 14_734
        "VD"       || 20.09 | 10_569
        "FR"       || 15.04 | 7_376
        "JU"       || 12.95 | 5_225
        "NE"       || 14.12 | 6_933
        "VS"       || 13.76 | 6_572
        "AG"       || 16.30 | 8_417
        "BE"       || 15.86 | 7_431
        "BL"       || 18.34 | 10_161
        "BS"       || 19.23 | 11_778
        "LU"       || 16.34 | 8_888
        "SG"       || 15.09 | 7_766
        "TI"       || 14.15 | 7_412
        "ZH"       || 20.44 | 12_659
        "AI"       || 16.91 | 9_137
        "AR"       || 15.10 | 7_954
        "GL"       || 16.22 | 7_899
        "GR"       || 15.75 | 9_000
        "NW"       || 17.45 | 13_461
        "OW"       || 15.91 | 10_904
        "SH"       || 13.98 | 8_176
        "SO"       || 14.70 | 6_800
        "SZ"       || 17.43 | 12_898
        "TG"       || 14.24 | 7_744
        "UR"       || 14.03 | 8_589
        "ZG"       || 21.19 | 18_795
    }

    def "returns the comparison assumptions with their source kind"() {
        when:
        Map<String, Parameter> parametersByCode = parameterRepository.findApplicable("VD", LocalDate.of(2026, 11, 29))
                .collectEntries { [it.code(), it] }

        then:
        ["ETF_RETURN_RATE", "SP500_RETURN_RATE", "HOME_PRICE_GROWTH_RATE", "MARKET_PRICE_PER_M2", "MARKET_RENT_PER_M2_MONTHLY"].every {
            parametersByCode[it].sourceKind() == "PRIVATE"
        }
        ["MORTGAGE_INTEREST_RATE", "RENT_GROWTH_RATE", "PILLAR2_INTEREST_RATE", "MIN_OWN_FUNDS_RATE"].every {
            parametersByCode[it].sourceKind() == "OFFICIAL"
        }
        parametersByCode["MARKET_PRICE_PER_M2"].unit() == "CHF"
        parametersByCode["PILLAR2_INTEREST_RATE"].value() == 0.0125
        parametersByCode["SP500_RETURN_RATE"].value() == 0.0929
    }

    def "growth defaults cover the same 1994-2026 period as the ETF return"() {
        when:
        Map<String, BigDecimal> currentRates = growthRatesOn(LocalDate.of(2026, 11, 29))
        Map<String, BigDecimal> previousRates = growthRatesOn(LocalDate.of(2026, 11, 28))

        then:
        currentRates == [HOME_PRICE_GROWTH_RATE: 0.01815, RENT_GROWTH_RATE: 0.01296]
        previousRates == [HOME_PRICE_GROWTH_RATE: 0.03831, RENT_GROWTH_RATE: 0.0296]
    }

    private Map<String, BigDecimal> growthRatesOn(LocalDate date) {
        parameterRepository.findApplicable("VD", date)
                .findAll { it.code() in ["HOME_PRICE_GROWTH_RATE", "RENT_GROWTH_RATE"] }
                .collectEntries { [it.code(), it.value()] }
    }

    def "raises the pillar 2 interest rate from 2027"() {
        expect:
        parameterRepository.findApplicable("VD", LocalDate.of(2027, 1, 1))
                .find { it.code() == "PILLAR2_INTEREST_RATE" }.value() == 0.02
    }

    private BigDecimal notionalRateOn(LocalDate date) {
        parameterRepository.findApplicable("VD", date).find { it.code() == "NOTIONAL_INTEREST_RATE" }.value()
    }


    def "upsert inserts, then reports unchanged, then updates a revised value"() {
        expect:
        upsertTestRate(0.020892) == UpsertOutcome.INSERTED
        upsertTestRate(0.020892) == UpsertOutcome.UNCHANGED
        upsertTestRate(0.021) == UpsertOutcome.UPDATED
        jdbcTemplate.queryForObject("SELECT COUNT(*) FROM parameter WHERE code = 'TEST_RATE'", Integer) == 1
        jdbcTemplate.queryForObject("SELECT value FROM parameter WHERE code = 'TEST_RATE'", BigDecimal) == 0.021
    }

    def "latest effective date ignores canton rows"() {
        given:
        jdbcTemplate.update("""
                INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
                ('TEST_RATE', NULL, 0.1, 'RATE', DATE '2026-10-01', 'https://example.test'),
                ('TEST_RATE', 'VD', 0.2, 'RATE', DATE '2026-12-01', 'https://example.test')
                """)

        expect:
        parameterRepository.findLatestEffectiveFrom("TEST_RATE") == Optional.of(LocalDate.of(2026, 10, 1))
        parameterRepository.findLatestEffectiveFrom("UNKNOWN_RATE") == Optional.empty()
    }

    private UpsertOutcome upsertTestRate(BigDecimal value) {
        parameterRepository.upsertNational("TEST_RATE", LocalDate.of(2026, 10, 1), value, "RATE",
                "https://example.test", "OFFICIAL")
    }

}
