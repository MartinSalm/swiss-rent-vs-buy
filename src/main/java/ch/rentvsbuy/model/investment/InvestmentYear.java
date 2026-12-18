package ch.rentvsbuy.model.investment;

import java.math.BigDecimal;

public record InvestmentYear(int year, BigDecimal contributed, BigDecimal invested) {
}
