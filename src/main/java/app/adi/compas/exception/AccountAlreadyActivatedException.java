package app.adi.compas.exception;

public class AccountAlreadyActivatedException extends RuntimeException {
	public AccountAlreadyActivatedException(String message) {
		super(message);
	}
}
