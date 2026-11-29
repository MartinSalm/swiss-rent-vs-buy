package ch.rentvsbuy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDate;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class FeeScaleNotFoundException extends RuntimeException {

	public FeeScaleNotFoundException(String scaleCode, String cantonCode, LocalDate date) {
		super("No fee scale " + scaleCode + " for canton " + cantonCode + " on " + date);
	}

}
