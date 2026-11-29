package ch.rentvsbuy.dto.purchase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.List;

public record PurchaseAnalysisRequest(
		@NotBlank String cantonCode,
		@NotNull @Positive @DecimalMax(MAX_AMOUNT) BigDecimal price,
		@NotNull @PositiveOrZero @DecimalMax(MAX_AMOUNT) BigDecimal ownFunds,
		@NotNull @PositiveOrZero @DecimalMax(MAX_AMOUNT) BigDecimal pillar2Funds,
		@NotNull @Positive @DecimalMax(MAX_AMOUNT) BigDecimal grossAnnualIncome,
		@NotNull List<@Valid @NotNull CostFactorRequest> costFactors,
		@NotNull @Valid BankRulesRequest bankRules) {

	public static final String MAX_AMOUNT = "1000000000";

	@AssertTrue
	public boolean isPillar2WithinOwnFunds() {
		if (ownFunds == null || pillar2Funds == null) {
			return true;
		}
		return pillar2Funds.compareTo(ownFunds) <= 0;
	}

}
