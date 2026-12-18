package ch.rentvsbuy.service.purchase;

import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.model.purchase.NotaryFee;
import ch.rentvsbuy.model.reference.Parameter;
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

	private final FeeScaleService feeScaleService;
	private final ParameterRepository parameterRepository;
	private final Clock swissClock;

	public NotaryFeeService(FeeScaleService feeScaleService, ParameterRepository parameterRepository,
			Clock swissClock) {
		this.feeScaleService = feeScaleService;
		this.parameterRepository = parameterRepository;
		this.swissClock = swissClock;
	}

	public NotaryFee saleFee(String cantonCode, BigDecimal price) {
		LocalDate today = LocalDate.now(swissClock);
		FeeScale notaryScale = feeScaleService.findScale(NOTARY_SALE_SCALE_CODE, cantonCode);
		BigDecimal vatRate = parameterRepository.findApplicable(cantonCode, today).stream()
				.filter(parameter -> VAT_RATE_CODE.equals(parameter.code()))
				.map(Parameter::value)
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Missing parameter " + VAT_RATE_CODE));
		BigDecimal feeWithVat = notaryScale.feeFor(price).multiply(BigDecimal.ONE.add(vatRate));
		return new NotaryFee(feeWithVat.setScale(0, RoundingMode.HALF_UP), notaryScale.sourceUrl());
	}

}
