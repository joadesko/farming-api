package app.adi.compas.rest;

import app.adi.compas.dto.GrantProvidedArchivedDTO;
import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.service.GrantProvidedArchivedService;
import io.swagger.v3.oas.annotations.Hidden;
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
@Tag(name = "Grant provided Archived API")
@Hidden
public class GrantProvidedArchivedController {
	private final GrantProvidedArchivedService grantProvidedArchivedService;
	@Operation(
			summary = "Manage grant provided archived",
			description = "This operation saves grant provided archived",
			responses = {
					@ApiResponse(responseCode = "200", description = "Grant provided archived saved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@PostMapping("/grant-response/{grantResponseId}/provided")
	public ResponseEntity<MessageResponseDTO> saveGrantProvidedArchived(@PathVariable String grantResponseId, @RequestBody GrantProvidedArchivedDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.grantProvidedArchivedService.saveGrantProvideArchived(grantResponseId, dto));
	}

}
