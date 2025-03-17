package app.adi.authorization.exception;

import lombok.Getter;

@Getter
public class FunctionalValidationException extends RuntimeException {
	private final String code;
	private final String defaultMessage;
	
	public FunctionalValidationException(String code, String defaultMessage) {
		super(defaultMessage);
		this.code = code;
		this.defaultMessage = defaultMessage;
	}
	
}
