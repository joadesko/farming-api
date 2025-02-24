package app.adi.authorization.rest;

import app.adi.authorization.dto.FertilizerDTO;
import app.adi.authorization.service.FertilizerService;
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
@Tag(name = "Fertilizer API")
@RequestMapping
public class FertilizerController {
	private final FertilizerService fertilizerService;
	@Operation(
			summary = "Get all fertilizers",
			description = "This operation retrieves fertilizer",
			responses = {
					@ApiResponse(responseCode = "200", description = "All fertilizers have been retrieved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@GetMapping("/fertilizers")
	public ResponseEntity<List<FertilizerDTO>> retrieveFertilizers() {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerService.getAllFertilizers());
	}

}
