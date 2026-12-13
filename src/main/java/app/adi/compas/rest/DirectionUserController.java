package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.DirectionUserCriteriaDTO;
import app.adi.compas.dto.DirectionUserDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.DirectionService;
import app.adi.compas.validation.UserRestValidator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.security.access.prepost.PreAuthorize;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Direction User API")
public class DirectionUserController {
	private final DirectionService directionService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Create direction user",
			responses = {
					@ApiResponse(responseCode = "201", description = "User has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/directions/{directionId}/users")
	@PreAuthorize("hasAuthority('CREATE_DIRECTION_USER')")
	public ResponseEntity<DirectionUserDTO> createDirectionUser(@PathVariable Integer directionId, @RequestBody DirectionUserDTO directionUserDTO) {
		this.userRestValidator.validateUserCni(directionUserDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.directionService.createDirectionUser(directionId, directionUserDTO));
	}
	
	@PutMapping("/directions/{directionId}/users/{directionUserId}")
	public ResponseEntity<DirectionUserDTO> updateDirectionUser(@PathVariable Integer directionId, @PathVariable String directionUserId, @RequestBody DirectionUserDTO directionUserDTO) {
		this.userRestValidator.validateUserCni(directionUserDTO);
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.updateDirectionUser(directionId, directionUserId, directionUserDTO));
	}
	
	@GetMapping("/directions/{directionId}/users/{directionUserId}")
	public ResponseEntity<DirectionUserDTO> retrieveDirectionUser(@PathVariable Integer directionId, @PathVariable String directionUserId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.retrieveDirectionUser(directionId, directionUserId));
	}
	
	@PutMapping("/directions/{directionId}/users")
	public ResponseEntity<PagedResults<DirectionUserDTO>> retrieveDirectionUsers(@PathVariable Integer directionId,
			@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) DirectionUserCriteriaDTO directionUserCriteriaDTO) {
		if (directionUserCriteriaDTO == null) {
			directionUserCriteriaDTO = new DirectionUserCriteriaDTO();
		}
		directionUserCriteriaDTO.setDirectionId(directionId);
		log.info("Retrieving all internal users [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.retrieveAllDirectionUsers(directionUserCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
}
