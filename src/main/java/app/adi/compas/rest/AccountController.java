package app.adi.compas.rest;

import app.adi.compas.dto.*;
import app.adi.compas.exception.InvalidCredentialException;
import app.adi.compas.security.jwt.JwtUtil;
import app.adi.compas.service.AccountService;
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
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Set;



@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Account API")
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
	
	@GetMapping("/account/permissions")
	public ResponseEntity<Set<String>> permissions(@AuthenticationPrincipal AuthorizationUserDTO user) {
		return ResponseEntity.ok(user.getUserProfileDTO().getGrantedAuthorities());
	}

	@PutMapping("/account/new-password")
	public ResponseEntity<MessageResponseDTO> changePassword(@RequestBody ChangePasswordDTO dto,
			@AuthenticationPrincipal AuthorizationUserDTO user) {
		dto.setUserId(user.getAccountDTO().getUserId());
		return ResponseEntity.status(HttpStatus.OK).body(this.accountService.changePassword(dto));
	}
	
	@PutMapping("/account/{userId}")
	public ResponseEntity<MessageResponseDTO> updateAccount(@PathVariable String userId, @RequestBody UpdateAccountDTO dto) {
		dto.setUserId(userId);
		return ResponseEntity.status(HttpStatus.OK).body(this.accountService.updateUserAccount(dto));
	}
	
	private Authentication authenticate(LoginRequestDTO loginRequestDTO) {
		try {
			return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword()));
		} catch (AuthenticationException authenticationException) {
			throw new InvalidCredentialException("INVALID_CREDENTIALS");
		}
	}
}
