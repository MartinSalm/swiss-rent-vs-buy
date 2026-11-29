package ch.rentvsbuy.service

import ch.rentvsbuy.model.ComparisonAssumptions
import ch.rentvsbuy.model.ComparisonInput
import ch.rentvsbuy.model.ComparisonResult
import ch.rentvsbuy.model.ComparisonYear
import spock.lang.Specification

class ComparisonCalculatorTest extends Specification {

    static final ComparisonAssumptions FLAT_ASSUMPTIONS = new ComparisonAssumptions(0.01, 0, 0, 0, 0, 0.01)

    def "year 0 starts both scenarios from the own funds"() {
        when:
        ComparisonYear start = simulate(baseInput()).years()[0]

        then:
        start.year() == 0
        start.buyerNetWorth() == 200_000
        start.renterNetWorth() == 200_000
        start.buyerAnnualCost() == 0
        start.renterAnnualRent() == 0
    }

    def "year 1 adds the cost difference to the renter portfolio"() {
        when:
        ComparisonYear firstYear = simulate(baseInput()).years()[1]

        then:
        firstYear.buyerAnnualCost() == 26_889
        firstYear.renterAnnualRent() == 24_000
        firstYear.renterPortfolio() == 202_889
        firstYear.buyerNetWorth() == 208_889
        firstYear.buyerNetWorth() == 208_889
    }

    def "amortization stops at the target"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(horizonYears: 20)).years()

        then:
        years[16].buyerNetWorth() == years[15].buyerNetWorth()
        years[15].buyerNetWorth() == 333_333
        years[16].buyerAnnualCost() == 16_667
    }

    def "renter draws on investments when renting costs more"() {
        when:
        ComparisonYear firstYear = simulate(baseInput(monthlyRent: 3_000)).years()[1]

        then:
        firstYear.renterPortfolio() == 190_889
        firstYear.buyerNetWorth() == 208_889
    }

    def "rent only changes the renter line"() {
        when:
        List<ComparisonYear> cheapRent = simulate(baseInput(monthlyRent: 1_500)).years()
        List<ComparisonYear> expensiveRent = simulate(baseInput(monthlyRent: 4_000)).years()

        then:
        cheapRent*.buyerNetWorth() == expensiveRent*.buyerNetWorth()
        cheapRent[5].renterNetWorth() > expensiveRent[5].renterNetWorth()
    }

    def "pillar 2 stays in the pension fund for the renter"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(pillar2Funds: 50_000,
                assumptions: new ComparisonAssumptions(0.01, 0, 0, 0, 0.0125, 0.01))).years()

        then:
        years[0].renterPortfolio() == 150_000
        years[0].renterNetWorth() == 200_000
        years[1].renterNetWorth() - years[1].renterPortfolio() == 50_625
    }

    def "mortgage above price is simulated"() {
        when:
        ComparisonResult comparison = simulate(baseInput(ownFunds: 20_000, mortgage: 1_015_000, annualAmortization: 23_222))

        then:
        comparison.years()[0].buyerNetWorth() == -15_000
        comparison.years()[0].renterPortfolio() == 20_000
    }

    def "no amortization when the mortgage is already at the target"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(mortgage: 600_000, annualAmortization: 0, ownFunds: 400_000)).years()

        then:
        years[1].buyerNetWorth() == 400_000
        years[2].buyerNetWorth() == 400_000
    }

    def "growth compounds yearly"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(assumptions: new ComparisonAssumptions(0.01, 0.02, 0.01, 0.05, 0, 0.01))).years()

        then:
        years[2].buyerNetWorth() == 1_040_400 - (800_000 - 2 * 8_889)
        years[2].renterAnnualRent() == 24_240
        years[1].renterPortfolio() == 200_000 * 1.05 + 2_889
    }

    def "returns one entry per year including year 0 and the crossing year"() {
        when:
        ComparisonResult comparison = simulate(baseInput(horizonYears: 3))

        then:
        comparison.years()*.year() == [0, 1, 2, 3]
        comparison.crossingYear() == 0
    }

    def "crossing year of #buyer against #renter is #expected"() {
        expect:
        ComparisonCalculator.crossingYear(buyer.collect { it as BigDecimal }, renter.collect { it as BigDecimal }) == expected

        where:
        buyer     | renter    || expected
        [1, 2, 3] | [2, 2, 2] || 1
        [3, 1, 3] | [2, 2, 2] || 2
        [1, 1]    | [2, 2]    || null
        [3, 3]    | [2, 2]    || 0
    }

    private static ComparisonResult simulate(ComparisonInput input) {
        new ComparisonCalculator().simulate(input)
    }

    private static ComparisonInput baseInput(Map overrides = [:]) {
        Map values = [ownFunds: 200_000, pillar2Funds: 0, mortgage: 800_000, annualAmortization: 8_889,
                      monthlyRent: 2_000, horizonYears: 5, assumptions: FLAT_ASSUMPTIONS] + overrides
        new ComparisonInput(1_000_000, values.ownFunds as BigDecimal, values.pillar2Funds as BigDecimal,
                values.mortgage as BigDecimal, values.annualAmortization as BigDecimal, 666_667,
                values.monthlyRent as BigDecimal, values.horizonYears as int, values.assumptions as ComparisonAssumptions)
    }

}
