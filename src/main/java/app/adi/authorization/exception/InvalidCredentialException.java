package app.adi.authorization.exception;

public class InvalidCredentialException  extends RuntimeException {
	public InvalidCredentialException(String msg) {
		super(msg);
	}
}
