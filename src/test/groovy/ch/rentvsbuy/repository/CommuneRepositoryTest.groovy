package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.Commune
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
class CommuneRepositoryTest extends Specification {

    static final int TEST_COMMUNE = 9999

    @Autowired
    CommuneRepository communeRepository

    @Autowired
    ParameterRepository parameterRepository

    @Autowired
    JdbcTemplate jdbcTemplate

    def setup() {
        jdbcTemplate.update("INSERT INTO commune (bfs_number, canton_code, name) VALUES (?, 'VD', 'Aaa-Testcommune')", TEST_COMMUNE)
    }

    def "lists the communes of a canton sorted by name"() {
        when:
        List<Commune> communes = communeRepository.findByCanton("VD")

        then:
        communes.contains(new Commune(TEST_COMMUNE, "Aaa-Testcommune"))
        communes*.name() == communes*.name().sort(false)
    }

    def "seeds all Vaud communes and resolves each communal rate"() {
        when:
        List<Commune> communes = communeRepository.findByCanton("VD").findAll { it.bfsNumber() != TEST_COMMUNE }
        Map<Integer, BigDecimal> ratesByCommune = communes.collectEntries { commune ->
            [commune.bfsNumber(), communalRate(commune.bfsNumber()).value()]
        }

        then:
        communes.size() == 300
        communes.contains(new Commune(5586, "Lausanne"))
        ratesByCommune[5586] == 0.011
        ratesByCommune[5482] == 0.0066
        ratesByCommune.values().every { it > 0 && it <= 0.011 }
    }

    def "seeds all Geneva communes"() {
        when:
        List<Commune> communes = communeRepository.findByCanton("GE")

        then:
        communes.size() == 45
        communes.contains(new Commune(6621, "Genève"))
    }

    def "stores a commune rate only where it differs from the canton rate"() {
        when:
        Integer communeRowCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM parameter WHERE code = 'TRANSFER_TAX_COMMUNAL_RATE' AND commune_bfs_number IS NOT NULL",
                Integer.class)

        then:
        communeRowCount == 1
        communalRate(5482).communeBfsNumber() == 5482
        communalRate(5586).communeBfsNumber() == null
    }

    def "commune #bfsNumber belongs to #cantonCode: #exists"() {
        expect:
        communeRepository.existsInCanton(bfsNumber, cantonCode) == exists

        where:
        bfsNumber    | cantonCode || exists
        TEST_COMMUNE | "VD"       || true
        TEST_COMMUNE | "GE"       || false
        1            | "VD"       || false
    }

    private Parameter communalRate(int bfsNumber) {
        parameterRepository.findApplicable("VD", bfsNumber, LocalDate.of(2026, 11, 29))
                .find { it.code() == "TRANSFER_TAX_COMMUNAL_RATE" }
    }

}
