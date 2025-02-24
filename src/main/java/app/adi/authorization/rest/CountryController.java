package app.adi.authorization.rest;

import app.adi.authorization.dto.CountryDTO;
import app.adi.authorization.service.CountryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Country API")
@RequestMapping
public class CountryController {
	private final CountryService countryService;
	@Operation(
			summary = "Get all country data",
			description = "This operation retrieves country data",
			responses = {
					@ApiResponse(responseCode = "200", description = "All country data retrieved"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	
	@GetMapping("/country/{countryCode}")
	public ResponseEntity<CountryDTO> getCountryData(@PathVariable String countryCode) {
		return ResponseEntity.status(HttpStatus.OK).body(this.countryService.getCountryData(countryCode));
	}

}
