package ch.rentvsbuy.importer.mortgage

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.importer.run.ImportRun
import ch.rentvsbuy.importer.run.ImportRunRepository
import ch.rentvsbuy.importer.run.ImportStatus
import ch.rentvsbuy.importer.snb.SnbClient
import org.spockframework.spring.SpringBean
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.client.RestClientException
import spock.lang.Specification

@Import(TestcontainersConfiguration)
@SpringBootTest
class MortgageRateImporterTest extends Specification {

    static final String HEADER = '﻿"CubeId";"zikrepro"\r\n"PublishingDate";"2026-12-01 14:30"\r\n\r\n"Date";"D0";"D1";"Value"\r\n'
    static final String HISTORY_CSV = HEADER + '"2007-12";"M";"10";"4.3"\r\n"2026-10";"M";"10";"2.08915942"\r\n'

    @SpringBean
    SnbClient snbClient = Mock()

    @Autowired
    MortgageRateImporter mortgageRateImporter

    @Autowired
    ImportRunRepository importRunRepository

    @Autowired
    JdbcTemplate jdbcTemplate

    def cleanup() {
        jdbcTemplate.update("DELETE FROM import_run")
        jdbcTemplate.update("DELETE FROM parameter WHERE code = 'MORTGAGE_INTEREST_RATE' AND effective_from <> DATE '2026-09-01'")
    }

    def "imports the full history on first run"() {
        given:
        snbClient.fetchMortgageRateEdition() >> "E1"
        snbClient.fetchMortgageRateCsv() >> HISTORY_CSV

        when:
        ImportStatus status = mortgageRateImporter.runImport()

        then:
        status == ImportStatus.SUCCESS
        mortgageRateOn("2007-12-01") == 0.043
        mortgageRateOn("2026-10-01") == 0.020892
        sourceUrlOn("2026-10-01") == "https://data.snb.ch/api/cube/zikrepro/data/csv/en?dimSel=D0(M),D1(10)"
        ImportRun lastRun = lastRun()
        lastRun.edition() == "E1"
        lastRun.rowsInserted() == 2
        lastRun.rowsUpdated() == 0
    }

    def "skips when the SNB edition has not changed"() {
        given:
        snbClient.fetchMortgageRateEdition() >> "E1"

        when:
        ImportStatus firstStatus = mortgageRateImporter.runImport()
        ImportStatus secondStatus = mortgageRateImporter.runImport()

        then:
        1 * snbClient.fetchMortgageRateCsv() >> HISTORY_CSV
        firstStatus == ImportStatus.SUCCESS
        secondStatus == ImportStatus.SKIPPED
        lastRun().status() == "SKIPPED"
    }

    def "updates a revised value without duplicating it"() {
        given:
        snbClient.fetchMortgageRateEdition() >>> ["E1", "E2"]
        snbClient.fetchMortgageRateCsv() >>> [HISTORY_CSV, HEADER + '"2026-10";"M";"10";"2.1"\r\n']

        when:
        mortgageRateImporter.runImport()
        ImportStatus revisedStatus = mortgageRateImporter.runImport()

        then:
        revisedStatus == ImportStatus.SUCCESS
        mortgageRateOn("2026-10-01") == 0.021
        rowCountOn("2026-10-01") == 1
        lastRun().rowsUpdated() == 1
        lastRun().rowsInserted() == 0
    }

    def "records a failed run and leaves data untouched"() {
        given:
        int rowsBefore = mortgageRowCount()
        snbClient.fetchMortgageRateEdition() >> { throw new RestClientException("SNB down") }

        when:
        ImportStatus status = mortgageRateImporter.runImport()

        then:
        status == ImportStatus.FAILED
        lastRun().status() == "FAILED"
        lastRun().errorMessage() == "SNB down"
        lastRun().finishedAt() != null
        mortgageRowCount() == rowsBefore
    }

    def "a malformed CSV fails the run without partial writes"() {
        given:
        int rowsBefore = mortgageRowCount()
        snbClient.fetchMortgageRateEdition() >> "E1"
        snbClient.fetchMortgageRateCsv() >> HEADER + '"2026-10";"M";"10";"2.1"\r\n"2026-11";"M";"10";"n/a"\r\n'

        when:
        ImportStatus status = mortgageRateImporter.runImport()

        then:
        status == ImportStatus.FAILED
        mortgageRowCount() == rowsBefore
    }

    private ImportRun lastRun() {
        importRunRepository.findLast(MortgageRateImporter.SOURCE).get()
    }

    private BigDecimal mortgageRateOn(String date) {
        jdbcTemplate.queryForObject("SELECT value FROM parameter WHERE code = 'MORTGAGE_INTEREST_RATE' AND canton_code IS NULL AND effective_from = CAST(? AS DATE)",
                BigDecimal, date)
    }

    private String sourceUrlOn(String date) {
        jdbcTemplate.queryForObject("SELECT source_url FROM parameter WHERE code = 'MORTGAGE_INTEREST_RATE' AND effective_from = CAST(? AS DATE)",
                String, date)
    }

    private int rowCountOn(String date) {
        jdbcTemplate.queryForObject("SELECT COUNT(*) FROM parameter WHERE code = 'MORTGAGE_INTEREST_RATE' AND effective_from = CAST(? AS DATE)",
                Integer, date)
    }

    private int mortgageRowCount() {
        jdbcTemplate.queryForObject("SELECT COUNT(*) FROM parameter WHERE code = 'MORTGAGE_INTEREST_RATE'", Integer)
    }

}
