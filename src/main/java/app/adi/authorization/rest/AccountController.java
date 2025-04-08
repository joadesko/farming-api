package app.adi.authorization.rest;

import app.adi.authorization.dto.*;
import app.adi.authorization.exception.InvalidCredentialException;
import app.adi.authorization.security.jwt.JwtUtil;
import app.adi.authorization.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Account API")
@RequestMapping
public class AccountController {
	private final AccountService accountService;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	@Operation(
			summary = "Activate user account",
			description = "This operation activates user account",
			responses = {
					@ApiResponse(responseCode = "201", description = "user Profile has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/sign-up")
	public ResponseEntity<MessageResponseDTO> activateAccount(@RequestBody ActivateAccountDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.accountService.activateAccount(dto));
	}
	
	@PostMapping("/login")
	public ResponseEntity<SessionDTO> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
		AuthorizationUserDTO authorizationUserDTO = (AuthorizationUserDTO) authenticate(loginRequestDTO).getPrincipal();
		String token = jwtUtil.generateJwtToken(authorizationUserDTO);
		return ResponseEntity.ok(new SessionDTO(token, authorizationUserDTO));
	}
	
	@PutMapping("/account/new-password")
	public ResponseEntity<MessageResponseDTO> changePassword(@RequestBody ChangePasswordDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.accountService.changePassword(dto));
	}
	
	
	private Authentication authenticate(LoginRequestDTO loginRequestDTO) {
		try {
			return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword()));
		} catch (AuthenticationException authenticationException) {
			throw new InvalidCredentialException("INVALID_CREDENTIALS");
		}
	}
}
