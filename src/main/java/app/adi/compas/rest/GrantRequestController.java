package app.adi.compas.rest;

import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.service.GrantRequestService;
import io.swagger.v3.oas.annotations.Hidden;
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
@Tag(name = "Grant request API")
@Hidden
public class GrantRequestController {
	private final GrantRequestService grantRequestService;
	@Operation(
			summary = "Grant request for campaign",
			description = "This operation saves grant request",
			responses = {
					@ApiResponse(responseCode = "201", description = "grant request saved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/grant-request")
	public ResponseEntity<MessageResponseDTO> saveGrantRequest(@RequestBody MobileGrantRequestDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.grantRequestService.saveGrantRequest(dto));
	}
	
	@GetMapping("/grant-request")
	public ResponseEntity<List<MobileGrantRequestDTO>> retrieveAllGrantRequests() {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantRequestService.retrieveAllGrantRequest());
	}
}
