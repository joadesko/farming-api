package app.adi.authorization.rest;

import app.adi.authorization.dto.OrganizationDTO;
import app.adi.authorization.service.OrganizationService;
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
@Tag(name = "organization API")
@RequestMapping
public class OrganizationController {
	private final OrganizationService organizationService;
	@Operation(
			summary = "Create organization",
			description = "This operation creates organization",
			responses = {
					@ApiResponse(responseCode = "201", description = "Organization has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/organizations")
	public ResponseEntity<OrganizationDTO> createOrganization(@RequestBody OrganizationDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.organizationService.createOrganization(dto));
	}
	@Operation(
			summary = "Create one producer",
			description = "This operation create agent and return userDTO model",
			responses = {
					@ApiResponse(responseCode = "201", description = "Producer has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@GetMapping("/organizations/{organizationId}")
	public ResponseEntity<OrganizationDTO> retrieveOrganization(@PathVariable Integer organizationId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.organizationService.findOrganizationById(organizationId));
	}
	@GetMapping("/organizations")
	public ResponseEntity<List<OrganizationDTO>> retrieveOrganizations() {
		return ResponseEntity.status(HttpStatus.OK).body(this.organizationService.findAllOrganizations());
	}

}
