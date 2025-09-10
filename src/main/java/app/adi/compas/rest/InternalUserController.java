package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.InternalUserCriteriaDTO;
import app.adi.compas.dto.InternalUserDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.InternalUserService;
import app.adi.compas.validation.UserRestValidator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "internal User API")
public class InternalUserController {
	private final InternalUserService internalUserService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Create internal user",
			responses = {
					@ApiResponse(responseCode = "201", description = "User has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/internal-users")
	public ResponseEntity<InternalUserDTO> createInternalUser(@RequestBody InternalUserDTO internalUserDTO) {
		this.userRestValidator.validateUserCni(internalUserDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.internalUserService.createInternalUser(internalUserDTO));
	}
	
	@PutMapping("/internal-users/{internalUserId}")
	public ResponseEntity<InternalUserDTO> updateInternalUser(@PathVariable String internalUserId, @RequestBody InternalUserDTO internalUserDTO) {
		this.userRestValidator.validateUserCni(internalUserDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.internalUserService.updateInternalUser(internalUserId, internalUserDTO));
	}
	
	@GetMapping("/internal-users/{internalUserId}")
	public ResponseEntity<InternalUserDTO> retrieveInternalUser(@PathVariable String internalUserId) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.internalUserService.retrieveInternalUser(internalUserId));
	}
	
	@PutMapping("/internal-users")
	public ResponseEntity<PagedResults<InternalUserDTO>> retrieveInternalUsers(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) InternalUserCriteriaDTO internalUserCriteriaDTO) {
		log.info("Retrieving all internal users [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.internalUserService.retrieveAllInternalUsers(internalUserCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
}
