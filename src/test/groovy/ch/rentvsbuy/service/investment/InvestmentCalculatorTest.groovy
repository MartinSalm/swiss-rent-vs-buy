package ch.rentvsbuy.service.investment

import ch.rentvsbuy.model.investment.InvestmentProjectionInput
import ch.rentvsbuy.model.investment.InvestmentYear
import spock.lang.Specification

class InvestmentCalculatorTest extends Specification {

    def "projects #description"() {
        when:
        List<InvestmentYear> rows = new InvestmentCalculator().project(
                new InvestmentProjectionInput(initial, monthly, years, rate))

        then:
        rows.size() == years + 1
        rows[0] == new InvestmentYear(0, initial, initial)
        rows[years].contributed() == expectedContributed
        rows[years].invested() == expectedInvested

        where:
        description                     | initial | monthly | years | rate  || expectedContributed | expectedInvested
        "compound growth on a lump sum" | 10_000  | 0       | 2     | 0.05  || 10_000              | 11_025
        "contributions at zero return"  | 0       | 100     | 3     | 0     || 3_600               | 3_600
        "lump sum plus contributions"   | 10_000  | 100     | 1     | 0.05  || 11_200              | 11_700
        "a negative return"             | 10_000  | 0       | 1     | -0.10 || 10_000              | 9_000
        "nothing to invest"             | 0       | 0       | 5     | 0.05  || 0                   | 0
    }

}
