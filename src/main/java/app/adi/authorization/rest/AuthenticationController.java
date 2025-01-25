package app.adi.authorization.rest;


import app.adi.authorization.dto.AuthorizationUserDTO;
import app.adi.authorization.dto.LoginRequestDTO;
import app.adi.authorization.dto.SessionDTO;
import app.adi.authorization.exception.InvalidCredentialException;
import app.adi.authorization.security.jwt.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AuthenticationController {
	
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	
	public AuthenticationController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}
	
	@PostMapping("/login")
	public ResponseEntity<SessionDTO> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
		AuthorizationUserDTO authorizationUserDTO = (AuthorizationUserDTO) authenticate(loginRequestDTO).getPrincipal();
		String token = jwtUtil.generateJwtToken(authorizationUserDTO);
		return ResponseEntity.ok(new SessionDTO(token, authorizationUserDTO));
	}
	
	private Authentication authenticate(LoginRequestDTO loginRequestDTO) {
		try {
			return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getAccountName(), loginRequestDTO.getPassword()));
		} catch (BadCredentialsException badCredentialsException) {
			throw new InvalidCredentialException("INVALID_CREDENTIALS");
		}
	}
	
}
