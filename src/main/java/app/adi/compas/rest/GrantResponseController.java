package app.adi.compas.rest;

import app.adi.compas.dto.GrantResponseDTO;
import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.dto.MobileGrantResponseDTO;
import app.adi.compas.service.GrantResponseService;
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
public class GrantResponseController {
	private final GrantResponseService grantResponseService;
	@Operation(
			summary = "Approve a request with fertilizers or reject it with a reason",
			description = "Supply grantRequestId and either approval or reason. The server records the administrator and date.",
			responses = {
					@ApiResponse(responseCode = "201", description = "grant request  response saved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/grant-response")
	public ResponseEntity<MessageResponseDTO> saveGrantRequestResponse(@RequestBody GrantResponseDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.grantResponseService.saveGrantRequestResponse(dto));
	}
	
	@GetMapping("/grant-response/{grantRequestId}")
	public ResponseEntity<MobileGrantResponseDTO> retrieveGrantRequestResponse(@PathVariable String grantRequestId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantResponseService.retrieveGrantRequestResponse(grantRequestId));
	}
	@GetMapping("/grant-response")
	public ResponseEntity<List<MobileGrantResponseDTO>> retrieveGrantRequestResponses() {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantResponseService.retrieveAllGrantResponses());
	}
}
