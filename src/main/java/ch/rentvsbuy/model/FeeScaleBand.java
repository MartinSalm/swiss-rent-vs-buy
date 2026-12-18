package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record FeeScaleBand(BigDecimal lowerBound, BigDecimal fixedAmount, BigDecimal rate) {
}
