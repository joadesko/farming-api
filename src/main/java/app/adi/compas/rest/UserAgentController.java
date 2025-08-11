package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.AgentCriteriaDTO;
import app.adi.compas.dto.UserAgentDTO;
import app.adi.compas.dto.UserAgentPageDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.UserAgentService;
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
@Tag(name = "Agent API")
public class UserAgentController {
	private final UserAgentService userAgentService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Agent handler",
			responses = {
					@ApiResponse(responseCode = "201", description = "Agent has been created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/agents")
	public ResponseEntity<UserDTO> createAgent(@RequestBody UserAgentDTO userAgentDTO) {
		this.userRestValidator.validateUserCni(userAgentDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userAgentService.createUserAgent(userAgentDTO));
	}
	
	@GetMapping("/agents/{agentId}")
	public ResponseEntity<UserAgentDTO> retrieveAgent(@PathVariable String agentId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userAgentService.retrieveAgent(agentId));
	}
	
	@PutMapping("/agents/{agentId}")
	public ResponseEntity<UserAgentDTO> updateAgent(@PathVariable String agentId, @RequestBody UserAgentDTO userAgentDTO) {
		this.userRestValidator.validateUserCni(userAgentDTO);
		return ResponseEntity.status(HttpStatus.OK).body(this.userAgentService.updateUserAgent(agentId, userAgentDTO));
	}
	
	@PutMapping("/agents")
	public ResponseEntity<PagedResults<UserAgentPageDTO>> retrieveAgents(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) AgentCriteriaDTO agentCriteriaDTO) {
		log.info("Retrieving all agents [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.userAgentService.retrieveAllAgents(agentCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
}
