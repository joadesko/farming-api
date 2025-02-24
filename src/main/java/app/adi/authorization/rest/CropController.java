package app.adi.authorization.rest;

import app.adi.authorization.dto.CropDTO;
import app.adi.authorization.service.CropService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Crop API")
@RequestMapping
public class CropController {
	private final CropService cropService;
	@Operation(
			summary = "Get all crops",
			description = "This operation retrieves all crops",
			responses = {
					@ApiResponse(responseCode = "200", description = "All crops have been retrieved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@GetMapping("/crops")
	public ResponseEntity<List<CropDTO>> retrieveCrops() {
		return ResponseEntity.status(HttpStatus.OK).body(this.cropService.getAllCrops());
	}

}
