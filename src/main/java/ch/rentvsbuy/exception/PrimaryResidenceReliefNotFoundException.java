package ch.rentvsbuy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDate;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PrimaryResidenceReliefNotFoundException extends RuntimeException {

	public PrimaryResidenceReliefNotFoundException(String cantonCode, LocalDate date) {
		super("No primary residence relief for canton " + cantonCode + " on " + date);
	}

}
