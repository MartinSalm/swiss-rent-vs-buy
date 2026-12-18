package ch.rentvsbuy.service.purchase;

import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.exception.FeeScaleNotFoundException;
import ch.rentvsbuy.model.purchase.FeeScale;
import ch.rentvsbuy.repository.CantonRepository;
import ch.rentvsbuy.repository.FeeScaleRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class FeeScaleService {

	private final FeeScaleRepository feeScaleRepository;
	private final CantonRepository cantonRepository;
	private final Clock swissClock;

	public FeeScaleService(FeeScaleRepository feeScaleRepository, CantonRepository cantonRepository, Clock swissClock) {
		this.feeScaleRepository = feeScaleRepository;
		this.cantonRepository = cantonRepository;
		this.swissClock = swissClock;
	}

	public List<FeeScale> findByCanton(String canton) {
		String cantonCode = canton.toUpperCase(Locale.ROOT);
		if (!cantonRepository.existsByCode(cantonCode)) {
			throw new CantonNotFoundException(canton);
		}
		return feeScaleRepository.findAllApplicable(cantonCode, LocalDate.now(swissClock));
	}

	public FeeScale findScale(String scaleCode, String cantonCode) {
		LocalDate today = LocalDate.now(swissClock);
		return feeScaleRepository.findApplicable(scaleCode, cantonCode, today)
				.orElseThrow(() -> new FeeScaleNotFoundException(scaleCode, cantonCode, today));
	}

}
