package app.adi.compas.rest;

import app.adi.compas.dto.FertilizerTypeDTO;
import app.adi.compas.service.FertilizerTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Fertilizer Type API")
public class FertilizerTypeController {
	private final FertilizerTypeService fertilizerTypeService;
	@Operation(
			summary = "Get all fertilizer types",
			description = "This operation retrieves fertilizer Types",
			responses = {
					@ApiResponse(responseCode = "200", description = "All fertilizer types have been retrieved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@GetMapping("/fertilizer-types")
	public ResponseEntity<List<FertilizerTypeDTO>> retrieveFertilizerTypes() {
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerTypeService.getAllFertilizerTypes());
	}

}
