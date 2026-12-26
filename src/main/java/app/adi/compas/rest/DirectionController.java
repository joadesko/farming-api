package app.adi.compas.rest;

import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.dto.AuthorizationUserDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import app.adi.compas.service.DirectionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "direction API")
public class DirectionController {
	private final DirectionService directionService;

	@PutMapping("/directions/{directionId}")
	public ResponseEntity<DirectionDTO> updateDirection(@PathVariable Integer directionId, @RequestBody DirectionDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.updateDirection(directionId, dto));
	}
	
	@GetMapping("/direction")
	public ResponseEntity<DirectionDTO> retrieveDirection(@AuthenticationPrincipal AuthorizationUserDTO user) {
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.retrieveDirection(user.getAccountDTO().getUserId()));
	}
}
