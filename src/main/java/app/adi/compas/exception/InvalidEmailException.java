package app.adi.compas.exception;

public class InvalidEmailException extends RuntimeException{
	public InvalidEmailException(String message) {
		super(message);
	}
}
