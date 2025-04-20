package app.adi.authorization.rest;

import app.adi.authorization.dto.GrantResponseDTO;
import app.adi.authorization.dto.GrantResponseMobileDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.service.GrantResponseService;
import app.adi.authorization.validation.GrantRequestValidator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Grant request  response API")
@RequestMapping
public class GrantResponseController {
	private final GrantResponseService grantResponseService;
	private final GrantRequestValidator grantRequestValidator;
	@Operation(
			summary = "Grant request  response for campaign",
			description = "This operation saves response for grant request",
			responses = {
					@ApiResponse(responseCode = "201", description = "grant request  response saved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/grant-response")
	public ResponseEntity<MessageResponseDTO> saveGrantRequestResponse(@RequestBody GrantResponseDTO dto) {
		this.grantRequestValidator.validateGrantRequestResponse(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.grantResponseService.saveGrantRequestResponse(dto));
	}
	
	@GetMapping("/grant-response/{grantRequestId}")
	public ResponseEntity<GrantResponseMobileDTO> retrieveGrantRequestResponse(@PathVariable String grantRequestId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantResponseService.retrieveGrantRequestResponse(grantRequestId));
	}
	@GetMapping("/grant-response")
	public ResponseEntity<List<GrantResponseMobileDTO>> retrieveGrantRequestResponses() {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantResponseService.retrieveAllGrantResponses());
	}
}
