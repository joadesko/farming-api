package app.adi.compas.rest;

import app.adi.compas.dto.RegionDTO;
import app.adi.compas.service.RegionService;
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
@Tag(name = "Region API")
public class RegionController {
	private final RegionService regionService;
	@Operation(
			summary = "Get all regions data",
			description = "This operation retrieves regions data",
			responses = {
					@ApiResponse(responseCode = "200", description = "All regions data retrieved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@GetMapping("/regions")
	public ResponseEntity<List<RegionDTO>> getRegionsData() {
		return ResponseEntity.status(HttpStatus.OK).body(this.regionService.getRegions());
	}

}
