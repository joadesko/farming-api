package app.adi.authorization.rest;

import app.adi.authorization.dto.FertilizerTypeDTO;
import app.adi.authorization.service.FertilizerTypeService;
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
@Tag(name = "fertilizer type API")
@RequestMapping
public class FertilizerTypeController {
	private final FertilizerTypeService fertilizerTypeService;
	@Operation(
			summary = "Create fertilizer type",
			description = "This operation creates fertilizer type",
			responses = {
					@ApiResponse(responseCode = "201", description = "fertilizer type has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/fertilizer-types")
	public ResponseEntity<FertilizerTypeDTO> createFertilizerType(@RequestBody FertilizerTypeDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.fertilizerTypeService.createFertilizerType(dto));
	}

	@PutMapping("/fertilizer-types/{fertilizerTypeId}")
	public ResponseEntity<FertilizerTypeDTO> updateFertilizerType(@PathVariable Integer fertilizerTypeId, @RequestBody FertilizerTypeDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerTypeService.updateFertilizerType(fertilizerTypeId, dto));
	}
	
	@GetMapping("/fertilizer-types")
	public ResponseEntity<List<FertilizerTypeDTO>> retrieveFertilizerTypes() {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerTypeService.getAllFertilizerTypes());
	}

}
