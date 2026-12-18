package ch.rentvsbuy.importer.snb

import spock.lang.Specification

import java.time.YearMonth

class SnbCsvParserTest extends Specification {

    static final String HEADER = '"Date";"D0";"D1";"Value"\r\n'
    static final String CSV = '﻿"CubeId";"zikrepro"\r\n"PublishingDate";"2026-12-01 14:30"\r\n\r\n' + HEADER +
            '"2007-12";"M";"10";"4.3"\r\n"2008-01";"M";"10";\r\n"2026-10";"M";"10";"2.08915942"\r\n'

    def "parses each month with a value and skips empty ones"() {
        expect:
        SnbCsvParser.parse(CSV) == [
                new SnbObservation(YearMonth.of(2007, 12), 4.3G),
                new SnbObservation(YearMonth.of(2026, 10), 2.08915942G)]
    }

    def "rejects a CSV without the data header"() {
        when:
        SnbCsvParser.parse('"CubeId";"zikrepro"\r\n')

        then:
        thrown(IllegalStateException)
    }

    def "rejects a non-numeric value"() {
        when:
        SnbCsvParser.parse(HEADER + '"2026-10";"M";"10";"n/a"\r\n')

        then:
        thrown(IllegalStateException)
    }

    def "rejects a CSV whose rows carry no value"() {
        when:
        SnbCsvParser.parse(HEADER + '"2026-10";"M";"10";\r\n"2026-11";"M"\r\n')

        then:
        thrown(IllegalStateException)
    }

}
