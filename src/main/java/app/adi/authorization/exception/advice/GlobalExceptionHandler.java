package app.adi.authorization.exception.advice;


import app.adi.authorization.dto.ResponseErrorDTO;
import app.adi.authorization.exception.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(value = NotFoundException.class)
	public ResponseEntity<ResponseErrorDTO> handleNotFoundException(NotFoundException notFoundException) {
		ResponseErrorDTO error = new ResponseErrorDTO("NOT_FOUND_ERROR", notFoundException.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.NOT_FOUND.value()));
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(value = InvalidCredentialException.class)
	public ResponseEntity<ResponseErrorDTO> handleAccessDeniedException(InvalidCredentialException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("UNAUTHORIZED", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.UNAUTHORIZED.value()));
		return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
	}
	@ExceptionHandler(value = UsernameNotFoundException.class)
	public ResponseEntity<ResponseErrorDTO> handleAccessDeniedException(UsernameNotFoundException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("Not Found", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.NOT_FOUND.value()));
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(value = NoContactsFoundException.class)
	public ResponseEntity<ResponseErrorDTO> handleNoContactsFoundException(NoContactsFoundException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("Bad Request", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.BAD_REQUEST.value()));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(value = InvalidEmailException.class)
	public ResponseEntity<ResponseErrorDTO> handleInvalidEmailException(InvalidEmailException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("Bad Request", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.BAD_REQUEST.value()));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(value = JsonProcessingException.class)
	public ResponseEntity<ResponseErrorDTO> handleJsonProcessingException(JsonProcessingException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("Error during Json processing", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.BAD_REQUEST.value()));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(value = NotSupportedRegistrationTypeException.class)
	public ResponseEntity<ResponseErrorDTO> handleNotSupportedException(NotSupportedRegistrationTypeException e) {
		ResponseErrorDTO error = new ResponseErrorDTO("Registration type not supported", e.getMessage());
		error.setTimestamp(LocalDateTime.now());
		error.setStatus((HttpStatus.NOT_ACCEPTABLE.value()));
		return new ResponseEntity<>(error, HttpStatus.NOT_ACCEPTABLE);
	}
}
