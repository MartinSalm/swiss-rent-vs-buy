package ch.rentvsbuy.model.purchase

import spock.lang.Specification

import java.time.LocalDate

class FeeScaleTest extends Specification {

    def "fee for #amount is #expectedFee"() {
        expect:
        vaudNotaryScale().feeFor(amount) == expectedFee

        where:
        amount    || expectedFee
        30_000    || 300
        100_000   || 700
        300_000   || 1_500
        1_000_000 || 2_875
        2_500_000 || 5_125
    }

    def "applies bands regardless of their stored order"() {
        given:
        FeeScale reversedScale = new FeeScale("TEST", "VD", 0, LocalDate.of(2016, 3, 1), "https://example.test",
                [new FeeScaleBand(100_000, 0, 0.004), new FeeScaleBand(0, 0, 0.007)])

        expect:
        reversedScale.feeFor(200_000) == 1_100
    }

    def "flat fee per bracket for #amount is #expectedFee"() {
        given:
        FeeScale flatScale = scaleOf([new FeeScaleBand(0, 800, 0), new FeeScaleBand(100_000, 300, 0)])

        expect:
        flatScale.feeFor(amount) == expectedFee

        where:
        amount  || expectedFee
        100_000 || 800
        100_001 || 1_100
    }

    def "a rate on the whole amount gives #expectedFee for #amount"() {
        given:
        FeeScale wholeAmountScale = scaleOf([new FeeScaleBand(0, 0, 0.01), new FeeScaleBand(500_000, 1_500, 0.013)])

        expect:
        wholeAmountScale.feeFor(amount) == expectedFee

        where:
        amount  || expectedFee
        500_000 || 5_000
        600_000 || 7_800
    }

    def "a last band without rate caps the fee"() {
        expect:
        scaleOf([new FeeScaleBand(0, 0, 0.002), new FeeScaleBand(2_500_000, 0, 0)]).feeFor(4_000_000) == 5_000
    }

    private static FeeScale scaleOf(List<FeeScaleBand> bands) {
        new FeeScale("TEST", "VD", 0, LocalDate.of(2026, 1, 1), "https://example.test", bands)
    }

    private static FeeScale vaudNotaryScale() {
        new FeeScale("NOTARY_SALE_FEE", "VD", 300, LocalDate.of(2016, 3, 1), "https://example.test", [
                new FeeScaleBand(0, 0, 0.007),
                new FeeScaleBand(100_000, 0, 0.004),
                new FeeScaleBand(300_000, 0, 0.0025),
                new FeeScaleBand(500_000, 0, 0.002),
                new FeeScaleBand(750_000, 0, 0.0015),
                new FeeScaleBand(1_000_000, 0, 0.0015),
                new FeeScaleBand(2_500_000, 0, 0.001),
                new FeeScaleBand(10_000_000, 0, 0.0005),
                new FeeScaleBand(20_000_000, 0, 0.00025)])
    }

}
