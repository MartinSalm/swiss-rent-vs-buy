package ch.rentvsbuy.model;

import java.math.BigDecimal;

public record InvestmentYear(int year, BigDecimal contributed, BigDecimal invested) {
}
