package app.adi.authorization.exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class UsernameNotFoundException extends ErrorResponseException {
	public UsernameNotFoundException(HttpStatusCode status) {
		super(status);
	}
}
