package ch.rentvsbuy.model.purchase;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public record FeeScale(
		String code,
		String cantonCode,
		BigDecimal minimumFee,
		LocalDate effectiveFrom,
		String sourceUrl,
		List<FeeScaleBand> bands) {

	public BigDecimal feeFor(BigDecimal amount) {
		List<FeeScaleBand> sortedBands = bands.stream()
				.sorted(Comparator.comparing(FeeScaleBand::lowerBound))
				.toList();
		BigDecimal bandedFee = BigDecimal.ZERO;
		for (int bandIndex = 0; bandIndex < sortedBands.size(); bandIndex++) {
			FeeScaleBand band = sortedBands.get(bandIndex);
			BigDecimal bandUpperBound = bandIndex + 1 < sortedBands.size()
					? sortedBands.get(bandIndex + 1).lowerBound()
					: amount;
			BigDecimal taxablePart = amount.min(bandUpperBound).subtract(band.lowerBound());
			if (taxablePart.signum() > 0) {
				bandedFee = bandedFee.add(band.fixedAmount()).add(taxablePart.multiply(band.rate()));
			}
		}
		return bandedFee.max(minimumFee);
	}

}
