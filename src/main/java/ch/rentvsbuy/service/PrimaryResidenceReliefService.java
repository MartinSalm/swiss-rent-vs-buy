package ch.rentvsbuy.service;

import ch.rentvsbuy.exception.PrimaryResidenceReliefNotFoundException;
import ch.rentvsbuy.model.Parameter;
import ch.rentvsbuy.model.PrimaryResidenceRelief;
import ch.rentvsbuy.repository.ParameterRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PrimaryResidenceReliefService {

	private static final String MAX_PRICE_CODE = "PRIMARY_RESIDENCE_MAX_PRICE";
	private static final String TRANSFER_TAX_REDUCTION_CODE = "PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION";
	private static final String MORTGAGE_TAX_REDUCTION_RATE_CODE = "PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE";

	private final ParameterRepository parameterRepository;
	private final Clock swissClock;

	public PrimaryResidenceReliefService(ParameterRepository parameterRepository, Clock swissClock) {
		this.parameterRepository = parameterRepository;
		this.swissClock = swissClock;
	}

	public PrimaryResidenceRelief findRelief(String cantonCode) {
		LocalDate today = LocalDate.now(swissClock);
		Map<String, BigDecimal> valuesByCode = parameterRepository.findApplicable(cantonCode, null, today).stream()
				.collect(Collectors.toMap(Parameter::code, Parameter::value));
		BigDecimal maximumPrice = valuesByCode.get(MAX_PRICE_CODE);
		BigDecimal transferTaxReduction = valuesByCode.get(TRANSFER_TAX_REDUCTION_CODE);
		BigDecimal mortgageTaxReductionRate = valuesByCode.get(MORTGAGE_TAX_REDUCTION_RATE_CODE);
		if (maximumPrice == null || transferTaxReduction == null || mortgageTaxReductionRate == null) {
			throw new PrimaryResidenceReliefNotFoundException(cantonCode, today);
		}
		return new PrimaryResidenceRelief(maximumPrice, transferTaxReduction, mortgageTaxReductionRate);
	}

}
