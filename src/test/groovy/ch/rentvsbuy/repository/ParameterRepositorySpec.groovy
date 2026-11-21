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
class ParameterRepositorySpec extends Specification {

    static final LocalDate VERIFICATION_DATE = LocalDate.of(2026, 11, 21)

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
                "TRANSFER_TAX_COMMUNAL_RATE"] as Set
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

    def "returns only national parameters for a canton without data"() {
        when:
        List<Parameter> parameters = parameterRepository.findApplicable("GE", VERIFICATION_DATE)

        then:
        parameters.size() == 7
        parameters.every { it.cantonCode() == null }
    }

    private BigDecimal notionalRateOn(LocalDate date) {
        parameterRepository.findApplicable("VD", date).find { it.code() == "NOTIONAL_INTEREST_RATE" }.value()
    }

}
