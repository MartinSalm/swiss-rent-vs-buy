package ch.rentvsbuy.model.purchase;

import java.math.BigDecimal;

public record FeeScaleBand(BigDecimal lowerBound, BigDecimal fixedAmount, BigDecimal rate) {
}
