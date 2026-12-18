package ch.rentvsbuy.service.reference;

import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.model.reference.Parameter;
import ch.rentvsbuy.repository.CantonRepository;
import ch.rentvsbuy.repository.ParameterRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class ParameterService {

	private final ParameterRepository parameterRepository;
	private final CantonRepository cantonRepository;
	private final Clock swissClock;

	public ParameterService(ParameterRepository parameterRepository, CantonRepository cantonRepository,
			Clock swissClock) {
		this.parameterRepository = parameterRepository;
		this.cantonRepository = cantonRepository;
		this.swissClock = swissClock;
	}

	public List<Parameter> findApplicable(String canton, LocalDate date) {
		String cantonCode = canton.toUpperCase(Locale.ROOT);
		if (!cantonRepository.existsByCode(cantonCode)) {
			throw new CantonNotFoundException(canton);
		}
		LocalDate referenceDate = date != null ? date : LocalDate.now(swissClock);
		return parameterRepository.findApplicable(cantonCode, referenceDate);
	}

}
