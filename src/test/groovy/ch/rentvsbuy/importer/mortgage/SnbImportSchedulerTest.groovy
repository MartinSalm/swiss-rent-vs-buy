package ch.rentvsbuy.importer.mortgage

import org.springframework.dao.DataAccessResourceFailureException
import spock.lang.Specification

class SnbImportSchedulerTest extends Specification {

    MortgageRateImporter mortgageRateImporter = Stub() {
        runImport() >> { throw new DataAccessResourceFailureException("database unavailable") }
    }
    SnbImportScheduler snbImportScheduler = new SnbImportScheduler(mortgageRateImporter)

    def "an import error at startup never stops the application"() {
        when:
        snbImportScheduler.importAtStartup()

        then:
        noExceptionThrown()
    }

    def "an import error on schedule is contained too"() {
        when:
        snbImportScheduler.importOnSchedule()

        then:
        noExceptionThrown()
    }

}
