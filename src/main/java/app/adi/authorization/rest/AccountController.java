package app.adi.authorization.rest;

import app.adi.authorization.dto.ActivateAccountDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Account API")
@RequestMapping
public class AccountController {
	private final AccountService accountService;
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
}
