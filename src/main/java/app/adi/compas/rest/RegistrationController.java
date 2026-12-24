package app.adi.compas.rest;

import app.adi.compas.dto.AuthorizationUserDTO;
import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;



@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Registration API")
public class RegistrationController {
	private final RegistrationService registrationService;
	@Operation(
			summary = "Registration producers and their fields",
			description = "This operation is to register the producers and their fields",
			responses = {
					@ApiResponse(responseCode = "201", description = "Producer has registered"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/registration")
	public ResponseEntity<RegistrationDTO> handleRegistration(@RequestBody RegistrationDTO dto,
			@AuthenticationPrincipal AuthorizationUserDTO user) {
		dto.setAgentId(user.getAccountDTO().getUserId());
		return ResponseEntity.status(HttpStatus.CREATED).body(this.registrationService.handleRegistration(dto));
	}
	
}
