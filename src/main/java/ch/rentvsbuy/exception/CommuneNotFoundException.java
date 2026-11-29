package ch.rentvsbuy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CommuneNotFoundException extends RuntimeException {

	public CommuneNotFoundException(String cantonCode, int bfsNumber) {
		super("Unknown commune for canton " + cantonCode + ": " + bfsNumber);
	}

}
