package ch.rentvsbuy.dto.purchase;

import java.math.BigDecimal;

public record AffordabilityCheckResponse(String code, BigDecimal required, BigDecimal actual, boolean passed) {
}
