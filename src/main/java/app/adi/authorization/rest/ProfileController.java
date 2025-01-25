package app.adi.authorization.rest;

import app.adi.authorization.dto.ProfileDTO;
import app.adi.authorization.service.ProfileService;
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
@Tag(name = "Profile API")
@RequestMapping
public class ProfileController {
	private final ProfileService profileService;
	@Operation(
			summary = "Create user profile",
			description = "This operation creates user profile",
			responses = {
					@ApiResponse(responseCode = "201", description = "user Profile has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/profiles")
	public ResponseEntity<ProfileDTO> createOrganization(@RequestBody ProfileDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.profileService.createProfile(dto));
	}

	@GetMapping("/profiles")
	public ResponseEntity<List<ProfileDTO>> retrieveOProfiles() {
		return ResponseEntity.status(HttpStatus.OK).body(this.profileService.getAllProfiles());
	}

}
