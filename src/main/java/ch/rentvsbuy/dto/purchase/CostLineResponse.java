package ch.rentvsbuy.dto.purchase;

import java.math.BigDecimal;

public record CostLineResponse(String code, BigDecimal amount, String sourceUrl) {
}
