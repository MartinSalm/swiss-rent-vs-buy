package ch.rentvsbuy.service;

import ch.rentvsbuy.exception.FeeScaleNotFoundException;
import ch.rentvsbuy.model.FeeScale;
import ch.rentvsbuy.model.NotaryFee;
import ch.rentvsbuy.model.Parameter;
import ch.rentvsbuy.repository.FeeScaleRepository;
import ch.rentvsbuy.repository.ParameterRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;

@Service
public class NotaryFeeService {

	private static final String NOTARY_SALE_SCALE_CODE = "NOTARY_SALE_FEE";
	private static final String VAT_RATE_CODE = "VAT_RATE";

	private final FeeScaleRepository feeScaleRepository;
	private final ParameterRepository parameterRepository;
	private final Clock swissClock;

	public NotaryFeeService(FeeScaleRepository feeScaleRepository, ParameterRepository parameterRepository,
			Clock swissClock) {
		this.feeScaleRepository = feeScaleRepository;
		this.parameterRepository = parameterRepository;
		this.swissClock = swissClock;
	}

	public NotaryFee saleFee(String cantonCode, BigDecimal price) {
		LocalDate today = LocalDate.now(swissClock);
		FeeScale notaryScale = feeScaleRepository.findApplicable(NOTARY_SALE_SCALE_CODE, cantonCode, today)
				.orElseThrow(() -> new FeeScaleNotFoundException(NOTARY_SALE_SCALE_CODE, cantonCode, today));
		BigDecimal vatRate = parameterRepository.findApplicable(cantonCode, null, today).stream()
				.filter(parameter -> VAT_RATE_CODE.equals(parameter.code()))
				.map(Parameter::value)
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Missing parameter " + VAT_RATE_CODE));
		BigDecimal feeWithVat = notaryScale.feeFor(price).multiply(BigDecimal.ONE.add(vatRate));
		return new NotaryFee(feeWithVat.setScale(0, RoundingMode.HALF_UP), notaryScale.sourceUrl());
	}

}
