package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.DirectionAgentCriteriaDTO;
import app.adi.compas.dto.DirectionAgentDTO;
import app.adi.compas.dto.DirectionAgentPageDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.DirectionAgentService;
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
@Tag(name = "Direction Agent API")
public class DirectionAgentController {
	private final DirectionAgentService directionAgentService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Create direction agent",
			responses = {
					@ApiResponse(responseCode = "201", description = "Agent has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/directions/{directionId}/agents")
	@PreAuthorize("hasAuthority('CREATE_AGENT')")
	public ResponseEntity<DirectionAgentDTO> createDirectionAgent(@PathVariable Integer directionId, @RequestBody DirectionAgentDTO directionAgentDTO) {
		this.userRestValidator.validateUserCni(directionAgentDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.directionAgentService.createDirectionAgent(directionId, directionAgentDTO));
	}
	
	@PutMapping("/directions/{directionId}/agents/{directionAgentId}")
	@PreAuthorize("hasAuthority('CREATE_AGENT')")
	public ResponseEntity<DirectionAgentDTO> updateDirectionAgent(@PathVariable Integer directionId, @PathVariable String directionAgentId, @RequestBody DirectionAgentDTO directionAgentDTO) {
		this.userRestValidator.validateUserCni(directionAgentDTO);
		return ResponseEntity.status(HttpStatus.OK).body(this.directionAgentService.updateDirectionAgent(directionId, directionAgentId, directionAgentDTO));
	}

	@GetMapping("/directions/{directionId}/agents/{directionAgentId}")
	public ResponseEntity<DirectionAgentDTO> retrieveDirectionAgent(@PathVariable Integer directionId, @PathVariable String directionAgentId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.directionAgentService.retrieveDirectionAgent(directionId, directionAgentId));
	}
	
	@PutMapping("/directions/{directionId}/agents")
	public ResponseEntity<PagedResults<DirectionAgentPageDTO>> retrieveDirectionAgents(@PathVariable Integer directionId,
			@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) DirectionAgentCriteriaDTO directionAgentCriteriaDTO) {
		if (directionAgentCriteriaDTO == null) {
			directionAgentCriteriaDTO = new DirectionAgentCriteriaDTO();
		}
		directionAgentCriteriaDTO.setDirectionId(directionId);
		log.info("Retrieving all direction agents [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.directionAgentService.retrieveAllDirectionAgents(directionAgentCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
}
