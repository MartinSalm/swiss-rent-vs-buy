package ch.rentvsbuy.dto.investment;

import ch.rentvsbuy.model.InvestmentYear;

import java.util.List;

public record InvestmentProjectionResponse(List<InvestmentYear> years) {
}
