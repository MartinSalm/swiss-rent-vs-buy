package ch.rentvsbuy.service;

import ch.rentvsbuy.exception.CantonNotFoundException;
import ch.rentvsbuy.model.Commune;
import ch.rentvsbuy.repository.CantonRepository;
import ch.rentvsbuy.repository.CommuneRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class CommuneService {

	private final CommuneRepository communeRepository;
	private final CantonRepository cantonRepository;

	public CommuneService(CommuneRepository communeRepository, CantonRepository cantonRepository) {
		this.communeRepository = communeRepository;
		this.cantonRepository = cantonRepository;
	}

	public List<Commune> findByCanton(String canton) {
		String cantonCode = canton.toUpperCase(Locale.ROOT);
		if (!cantonRepository.existsByCode(cantonCode)) {
			throw new CantonNotFoundException(canton);
		}
		return communeRepository.findByCanton(cantonCode);
	}

}
