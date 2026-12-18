package ch.rentvsbuy.service.reference;

import ch.rentvsbuy.model.reference.Canton;
import ch.rentvsbuy.repository.CantonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CantonService {

	private final CantonRepository cantonRepository;

	public CantonService(CantonRepository cantonRepository) {
		this.cantonRepository = cantonRepository;
	}

	public List<Canton> findSupported() {
		return cantonRepository.findWithNotaryScale();
	}

}
