package ch.rentvsbuy.service;

import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.exception.CommuneNotFoundException;
import ch.rentvsbuy.model.Parameter;
import ch.rentvsbuy.repository.CantonRepository;
import ch.rentvsbuy.repository.CommuneRepository;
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
	private final CommuneRepository communeRepository;
	private final Clock swissClock;

	public ParameterService(ParameterRepository parameterRepository, CantonRepository cantonRepository,
			CommuneRepository communeRepository, Clock swissClock) {
		this.parameterRepository = parameterRepository;
		this.cantonRepository = cantonRepository;
		this.communeRepository = communeRepository;
		this.swissClock = swissClock;
	}

	public List<Parameter> findApplicable(String canton, Integer communeBfsNumber, LocalDate date) {
		String cantonCode = canton.toUpperCase(Locale.ROOT);
		if (!cantonRepository.existsByCode(cantonCode)) {
			throw new CantonNotFoundException(canton);
		}
		if (communeBfsNumber != null && !communeRepository.existsInCanton(communeBfsNumber, cantonCode)) {
			throw new CommuneNotFoundException(cantonCode, communeBfsNumber);
		}
		LocalDate referenceDate = date != null ? date : LocalDate.now(swissClock);
		return parameterRepository.findApplicable(cantonCode, communeBfsNumber, referenceDate);
	}

}
