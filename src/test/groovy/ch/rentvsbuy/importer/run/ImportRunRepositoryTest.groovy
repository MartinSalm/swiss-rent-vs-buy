package ch.rentvsbuy.importer.run

import ch.rentvsbuy.TestcontainersConfiguration
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.transaction.annotation.Transactional
import spock.lang.Specification

import java.time.Instant

@Import(TestcontainersConfiguration)
@SpringBootTest
@Transactional
class ImportRunRepositoryTest extends Specification {

    static final String SOURCE = "TEST_SOURCE"
    static final Instant STARTED_AT = Instant.parse("2026-12-13T05:00:00Z")
    static final Instant FINISHED_AT = Instant.parse("2026-12-13T05:00:02Z")

    @Autowired
    ImportRunRepository importRunRepository

    def "records a run from start to finish"() {
        given:
        long runId = importRunRepository.start(SOURCE, STARTED_AT)

        when:
        importRunRepository.finish(runId, ImportStatus.SUCCESS, FINISHED_AT, "20261201_1430", 227, 0, null)
        ImportRun lastRun = importRunRepository.findLast(SOURCE).get()

        then:
        lastRun.id() == runId
        lastRun.status() == "SUCCESS"
        lastRun.startedAt() == STARTED_AT
        lastRun.finishedAt() == FINISHED_AT
        lastRun.edition() == "20261201_1430"
        lastRun.rowsInserted() == 227
        lastRun.rowsUpdated() == 0
        lastRun.errorMessage() == null
    }

    def "a started run is RUNNING until finished"() {
        when:
        importRunRepository.start(SOURCE, STARTED_AT)

        then:
        importRunRepository.findLast(SOURCE).get().status() == "RUNNING"
        importRunRepository.findLastSuccess(SOURCE).isEmpty()
    }

    def "last success ignores later skipped and failed runs"() {
        given:
        long successId = importRunRepository.start(SOURCE, STARTED_AT)
        importRunRepository.finish(successId, ImportStatus.SUCCESS, FINISHED_AT, "E1", 1, 0, null)
        long failedId = importRunRepository.start(SOURCE, STARTED_AT.plusSeconds(60))
        importRunRepository.finish(failedId, ImportStatus.FAILED, FINISHED_AT.plusSeconds(60), null, 0, 0, "SNB down")

        expect:
        importRunRepository.findLastSuccess(SOURCE).get().id() == successId
        importRunRepository.findLast(SOURCE).get().status() == "FAILED"
        importRunRepository.findLast(SOURCE).get().errorMessage() == "SNB down"
    }

}
