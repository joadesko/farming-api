package app.adi.authorization.exception;

public class AccountAlreadyActivatedException extends RuntimeException {
	public AccountAlreadyActivatedException(String message) {
		super(message);
	}
}
