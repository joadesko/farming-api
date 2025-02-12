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
@Tag(name = "fertilizer API")
@RequestMapping
public class FertilizerController {
	private final FertilizerService fertilizerService;
	@Operation(
			summary = "Create fertilizer",
			description = "This operation creates fertilizer",
			responses = {
					@ApiResponse(responseCode = "201", description = "fertilizer has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/fertilizers")
	public ResponseEntity<FertilizerDTO> createFertilizer(@RequestBody FertilizerDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.fertilizerService.createFertilizer(dto));
	}

	@PutMapping("/fertilizers/{fertilizerId}")
	public ResponseEntity<FertilizerDTO> updateFertilizer(@PathVariable Integer fertilizerId, @RequestBody FertilizerDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerService.updateFertilizer(fertilizerId, dto));
	}
	
	@GetMapping("/fertilizers")
	public ResponseEntity<List<FertilizerDTO>> retrieveFertilizers() {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerService.getAllFertilizers());
	}

}
