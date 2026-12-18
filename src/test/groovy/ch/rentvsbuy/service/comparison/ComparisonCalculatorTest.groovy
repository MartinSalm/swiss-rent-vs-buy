package ch.rentvsbuy.service.comparison

import ch.rentvsbuy.model.comparison.ComparisonAssumptions
import ch.rentvsbuy.model.comparison.ComparisonInput
import ch.rentvsbuy.model.comparison.ComparisonResult
import ch.rentvsbuy.model.comparison.ComparisonYear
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
        start.buyerPortfolio() == 0
        start.buyerMonthlySavings() == 0
        start.renterMonthlySavings() == 0
    }

    def "year 1: each scenario invests the monthly budget minus its own housing cost"() {
        when:
        ComparisonYear firstYear = simulate(baseInput()).years()[1]

        then:
        firstYear.buyerAnnualCost() == 26_889
        firstYear.renterAnnualRent() == 24_000
        firstYear.renterMonthlySavings() == 1_000
        firstYear.buyerMonthlySavings() == 759
        firstYear.renterPortfolio() == 212_000
        firstYear.buyerPortfolio() == 9_111
        firstYear.renterNetWorth() == 212_000
        firstYear.buyerNetWorth() == 218_000
    }

    def "a cheap home does not drain the renter portfolio"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(price: 200_000, ownFunds: 200_000, mortgage: 0,
                annualAmortization: 0, horizonYears: 25)).years()

        then:
        years*.renterPortfolio().every { it > 0 }
        years[25].renterPortfolio() == 200_000 + 25 * 12_000
    }

    def "budget below the housing cost draws on investments"() {
        when:
        ComparisonYear firstYear = simulate(baseInput(monthlyBudget: 1_500)).years()[1]

        then:
        firstYear.renterMonthlySavings() == -500
        firstYear.renterPortfolio() == 194_000
        firstYear.buyerPortfolio() == -8_889
    }

    def "own funds left after the purchase are invested by the buyer"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(ownFunds: 1_100_000, mortgage: 0, annualAmortization: 0,
                purchaseCosts: 40_000)).years()

        then:
        years[0].buyerPortfolio() == 60_000
        years[0].buyerNetWorth() == 1_060_000
        years[0].renterNetWorth() == 1_100_000
    }

    def "rent only changes the renter line"() {
        when:
        List<ComparisonYear> cheapRent = simulate(baseInput(monthlyRent: 1_500)).years()
        List<ComparisonYear> expensiveRent = simulate(baseInput(monthlyRent: 4_000)).years()

        then:
        cheapRent*.buyerNetWorth() == expensiveRent*.buyerNetWorth()
        cheapRent[5].renterNetWorth() > expensiveRent[5].renterNetWorth()
    }

    def "home price only changes the buyer line"() {
        when:
        List<ComparisonYear> cheapHome = simulate(baseInput(price: 500_000, mortgage: 300_000)).years()
        List<ComparisonYear> expensiveHome = simulate(baseInput()).years()

        then:
        cheapHome*.renterNetWorth() == expensiveHome*.renterNetWorth()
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
        ComparisonResult comparison = simulate(baseInput(ownFunds: 20_000, mortgage: 1_015_000, annualAmortization: 23_222,
                purchaseCosts: 35_000))

        then:
        comparison.years()[0].buyerNetWorth() == -15_000
        comparison.years()[0].renterPortfolio() == 20_000
    }

    def "no amortization when the mortgage is already at the target"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(mortgage: 600_000, annualAmortization: 0, ownFunds: 400_000)).years()

        then:
        years[1].buyerNetWorth() - years[1].buyerPortfolio() == 400_000
        years[2].buyerNetWorth() - years[2].buyerPortfolio() == 400_000
    }

    def "growth compounds yearly"() {
        when:
        List<ComparisonYear> years = simulate(baseInput(assumptions: new ComparisonAssumptions(0.01, 0.02, 0.01, 0.05, 0, 0.01))).years()

        then:
        years[2].buyerNetWorth() - years[2].buyerPortfolio() == 1_040_400 - (800_000 - 2 * 8_889)
        years[2].renterAnnualRent() == 24_240
        years[1].renterPortfolio() == 200_000 * 1.05 + 12_000
        years[2].buyerPortfolio() == Math.round(9_111 * 1.05 + 36_000 - (8_000 - 88.89 + 10_200 + 8_889))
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
        Map values = [price        : 1_000_000, ownFunds: 200_000, pillar2Funds: 0, mortgage: 800_000,
                      annualAmortization: 8_889, purchaseCosts: 0, monthlyRent: 2_000, monthlyBudget: 3_000,
                      horizonYears : 5, assumptions: FLAT_ASSUMPTIONS] + overrides
        new ComparisonInput(values.price as BigDecimal, values.ownFunds as BigDecimal, values.pillar2Funds as BigDecimal,
                values.mortgage as BigDecimal, values.annualAmortization as BigDecimal,
                (values.price as BigDecimal) * 0.666667, values.purchaseCosts as BigDecimal,
                values.monthlyRent as BigDecimal, values.monthlyBudget as BigDecimal, values.horizonYears as int,
                values.assumptions as ComparisonAssumptions)
    }

}
