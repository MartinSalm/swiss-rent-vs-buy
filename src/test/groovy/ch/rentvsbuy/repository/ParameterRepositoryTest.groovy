package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.Parameter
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
    static final int TEST_COMMUNE = 9999

    @Autowired
    ParameterRepository parameterRepository

    @Autowired
    JdbcTemplate jdbcTemplate

    def "returns national and Vaud parameters in force"() {
        when:
        List<Parameter> parameters = parameterRepository.findApplicable("VD", null, VERIFICATION_DATE)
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
        parameterRepository.findApplicable("VD", null, LocalDate.of(2012, 1, 1)).isEmpty()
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
        parameterRepository.findApplicable("VD", null, VERIFICATION_DATE).find { it.code() == "TEST_RATE" }.value() == 0.2
    }

    def "returns only national parameters for a canton without data"() {
        when:
        List<Parameter> parameters = parameterRepository.findApplicable("GE", null, VERIFICATION_DATE)

        then:
        parameters.size() == 14
        parameters.every { it.cantonCode() == null }
    }

    def "returns the comparison assumptions with their source kind"() {
        when:
        Map<String, Parameter> parametersByCode = parameterRepository.findApplicable("VD", null, LocalDate.of(2026, 11, 29))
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
        parameterRepository.findApplicable("VD", null, date)
                .findAll { it.code() in ["HOME_PRICE_GROWTH_RATE", "RENT_GROWTH_RATE"] }
                .collectEntries { [it.code(), it.value()] }
    }

    def "market rent and price for #description"() {
        when:
        Map<String, Parameter> parametersByCode = parameterRepository.findApplicable("VD", communeBfsNumber, LocalDate.of(2026, 12, 4))
                .collectEntries { [it.code(), it] }

        then:
        parametersByCode["MARKET_RENT_PER_M2_MONTHLY"].value() == rentPerM2
        parametersByCode["MARKET_RENT_PER_M2_MONTHLY"].sourceKind() == "OFFICIAL"
        parametersByCode["MARKET_PRICE_PER_M2"].value() == pricePerM2
        parametersByCode["MARKET_RENT_PER_M2_MONTHLY"].communeBfsNumber() == communeRow

        where:
        description                       | communeBfsNumber || rentPerM2 | pricePerM2 | communeRow
        "the canton"                      | null             || 20.09     | 10569      | null
        "Nyon"                            | 5724             || 22.55     | 13962      | 5724
        "Oron"                            | 5805             || 19.30     | 7884       | 5805
        "Saint-Prex, without commune data" | 5646             || 20.09     | 10569      | null
    }

    def "raises the pillar 2 interest rate from 2027"() {
        expect:
        parameterRepository.findApplicable("VD", null, LocalDate.of(2027, 1, 1))
                .find { it.code() == "PILLAR2_INTEREST_RATE" }.value() == 0.02
    }

    def "uses the commune row over the canton row"() {
        given:
        insertTestCommune()
        insertCommunalRate(0.007, "2026-01-01")

        expect:
        communalRate(TEST_COMMUNE, VERIFICATION_DATE) == 0.007
    }

    def "keeps the commune row when the canton row is newer"() {
        given:
        insertTestCommune()
        insertCommunalRate(0.007, "2025-01-01")

        expect:
        communalRate(TEST_COMMUNE, VERIFICATION_DATE) == 0.007
    }

    def "falls back to the canton row without commune"() {
        given:
        insertTestCommune()
        insertCommunalRate(0.007, "2026-01-01")

        expect:
        communalRate(null, VERIFICATION_DATE) == 0.011
    }

    def "uses the latest commune version in force"() {
        given:
        insertTestCommune()
        insertCommunalRate(0.007, "2026-01-01")
        insertCommunalRate(0.008, "2027-01-01")

        expect:
        communalRate(TEST_COMMUNE, VERIFICATION_DATE) == 0.007
        communalRate(TEST_COMMUNE, LocalDate.of(2027, 1, 1)) == 0.008
    }

    def "returns the commune of a commune-level row"() {
        given:
        insertTestCommune()
        insertCommunalRate(0.007, "2026-01-01")

        expect:
        parameterRepository.findApplicable("VD", TEST_COMMUNE, VERIFICATION_DATE)
                .find { it.code() == "TRANSFER_TAX_COMMUNAL_RATE" }.communeBfsNumber() == TEST_COMMUNE
    }

    private void insertTestCommune() {
        jdbcTemplate.update("INSERT INTO commune (bfs_number, canton_code, name) VALUES (?, 'VD', 'Testcommune')", TEST_COMMUNE)
    }

    private void insertCommunalRate(BigDecimal rate, String effectiveFrom) {
        jdbcTemplate.update("""
                INSERT INTO parameter (code, canton_code, commune_bfs_number, value, unit, effective_from, source_url)
                VALUES ('TRANSFER_TAX_COMMUNAL_RATE', 'VD', ?, ?, 'RATE', CAST(? AS DATE), 'https://example.test')
                """, TEST_COMMUNE, rate, effectiveFrom)
    }

    private BigDecimal communalRate(Integer communeBfsNumber, LocalDate date) {
        parameterRepository.findApplicable("VD", communeBfsNumber, date).find { it.code() == "TRANSFER_TAX_COMMUNAL_RATE" }.value()
    }

    private BigDecimal notionalRateOn(LocalDate date) {
        parameterRepository.findApplicable("VD", null, date).find { it.code() == "NOTIONAL_INTEREST_RATE" }.value()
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
