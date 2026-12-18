package ch.rentvsbuy.importer.freshness

import ch.rentvsbuy.importer.mortgage.MortgageRateImporter
import ch.rentvsbuy.importer.run.ImportRun
import ch.rentvsbuy.importer.run.ImportRunRepository
import ch.rentvsbuy.repository.ParameterRepository
import spock.lang.Specification

import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId

class DataFreshnessServiceTest extends Specification {

    static final ZoneId ZURICH = ZoneId.of("Europe/Zurich")
    static final Duration MAX_AGE = Duration.ofDays(75)
    static final ImportRun SUCCESSFUL_RUN = new ImportRun(1, MortgageRateImporter.SOURCE,
            Instant.parse("2026-12-02T05:00:00Z"), Instant.parse("2026-12-02T05:00:03Z"), "SUCCESS",
            "20261201_1430", 227, 0, null)

    ImportRunRepository importRunRepository = Stub()
    ParameterRepository parameterRepository = Stub() {
        findLatestEffectiveFrom("MORTGAGE_INTEREST_RATE") >> Optional.of(LocalDate.of(2026, 10, 1))
    }

    def "is #expected on #today"() {
        given:
        importRunRepository.findLastSuccess(MortgageRateImporter.SOURCE) >> Optional.of(SUCCESSFUL_RUN)
        importRunRepository.findLast(MortgageRateImporter.SOURCE) >> Optional.of(SUCCESSFUL_RUN)

        when:
        DataFreshness freshness = serviceOn(today).check()

        then:
        freshness.status() == expected
        freshness.source() == MortgageRateImporter.SOURCE
        freshness.latestObservation() == YearMonth.of(2026, 10)
        freshness.lastSuccessAt() == SUCCESSFUL_RUN.finishedAt()
        freshness.lastRunStatus() == "SUCCESS"

        where:
        today        || expected
        "2027-01-14" || "FRESH"
        "2027-01-15" || "STALE"
    }

    def "is stale without any successful run"() {
        given:
        importRunRepository.findLastSuccess(MortgageRateImporter.SOURCE) >> Optional.empty()
        importRunRepository.findLast(MortgageRateImporter.SOURCE) >> Optional.empty()

        when:
        DataFreshness freshness = serviceOn("2026-12-13").check()

        then:
        freshness.status() == "STALE"
        freshness.lastSuccessAt() == null
        freshness.lastRunStatus() == null
    }

    private DataFreshnessService serviceOn(String today) {
        Clock clock = Clock.fixed(LocalDate.parse(today).atTime(12, 0).atZone(ZURICH).toInstant(), ZURICH)
        new DataFreshnessService(importRunRepository, parameterRepository, clock, MAX_AGE)
    }

}
