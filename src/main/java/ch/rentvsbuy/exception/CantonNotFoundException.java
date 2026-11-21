package ch.rentvsbuy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CantonNotFoundException extends RuntimeException {

	public CantonNotFoundException(String cantonCode) {
		super("Unknown canton: " + cantonCode);
	}

}
