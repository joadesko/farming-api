package app.adi.authorization.rest;

import app.adi.authorization.dto.RegistrationDTO;
import app.adi.authorization.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Registration API")
@RequestMapping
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
	public ResponseEntity<RegistrationDTO> register(@RequestBody RegistrationDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.registrationService.createRegistration(dto));
	}
	
	@Operation(
			summary = "Update Registration producers and their fields",
			description = "This operation is to update a registration process",
			responses = {
					@ApiResponse(responseCode = "201", description = "Producer has registered"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PutMapping("/registration/{registrationId}")
	public ResponseEntity<RegistrationDTO> register(@PathVariable String registrationId, @RequestBody RegistrationDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.registrationService.updateRegistration(registrationId, dto));
	}
}
