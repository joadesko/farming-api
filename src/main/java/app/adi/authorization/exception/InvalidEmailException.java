package app.adi.authorization.exception;

public class InvalidEmailException extends RuntimeException{
	public InvalidEmailException(String message) {
		super(message);
	}
}
