package ch.rentvsbuy.service.purchase;

import ch.rentvsbuy.exception.PrimaryResidenceReliefNotFoundException;
import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.model.purchase.PrimaryResidenceRelief;
import ch.rentvsbuy.model.reference.Parameter;
import ch.rentvsbuy.repository.FeeScaleRepository;
import ch.rentvsbuy.repository.ParameterRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PrimaryResidenceReliefService {

	private static final String BASE_REDUCTION_SCALE_CODE = "PRIMARY_RESIDENCE_BASE_REDUCTION";
	private static final String MAX_PRICE_CODE = "PRIMARY_RESIDENCE_MAX_PRICE";
	private static final String TRANSFER_TAX_REDUCTION_CODE = "PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION";
	private static final String MORTGAGE_TAX_REDUCTION_RATE_CODE = "PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE";

	private final ParameterRepository parameterRepository;
	private final FeeScaleRepository feeScaleRepository;
	private final Clock swissClock;

	public PrimaryResidenceReliefService(ParameterRepository parameterRepository, FeeScaleRepository feeScaleRepository,
			Clock swissClock) {
		this.parameterRepository = parameterRepository;
		this.feeScaleRepository = feeScaleRepository;
		this.swissClock = swissClock;
	}

	public PrimaryResidenceRelief findRelief(String cantonCode, BigDecimal price) {
		LocalDate today = LocalDate.now(swissClock);
		Optional<FeeScale> baseReductionScale =
				feeScaleRepository.findApplicable(BASE_REDUCTION_SCALE_CODE, cantonCode, today);
		if (baseReductionScale.isPresent()) {
			return new PrimaryResidenceRelief(BigDecimal.ZERO, baseReductionScale.get().feeFor(price), BigDecimal.ZERO);
		}
		return findFixedReduction(cantonCode, price, today);
	}

	private PrimaryResidenceRelief findFixedReduction(String cantonCode, BigDecimal price, LocalDate today) {
		Map<String, BigDecimal> valuesByCode = parameterRepository.findApplicable(cantonCode, today).stream()
				.collect(Collectors.toMap(Parameter::code, Parameter::value));
		BigDecimal maximumPrice = valuesByCode.get(MAX_PRICE_CODE);
		BigDecimal transferTaxReduction = valuesByCode.get(TRANSFER_TAX_REDUCTION_CODE);
		BigDecimal mortgageTaxReductionRate = valuesByCode.get(MORTGAGE_TAX_REDUCTION_RATE_CODE);
		if (maximumPrice == null || transferTaxReduction == null || mortgageTaxReductionRate == null) {
			throw new PrimaryResidenceReliefNotFoundException(cantonCode, today);
		}
		if (price.compareTo(maximumPrice) > 0) {
			return PrimaryResidenceRelief.NONE;
		}
		return new PrimaryResidenceRelief(transferTaxReduction, BigDecimal.ZERO, mortgageTaxReductionRate);
	}

}
