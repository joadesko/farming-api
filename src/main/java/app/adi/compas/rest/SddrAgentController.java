package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.SddrAgentCriteriaDTO;
import app.adi.compas.dto.SddrAgentDTO;
import app.adi.compas.dto.SddrAgentPageDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.SddrAgentService;
import app.adi.compas.validation.UserRestValidator;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@RestController
@AllArgsConstructor
@Tag(name = "SDDR Agent API")
public class SddrAgentController {
	private final SddrAgentService sddrAgentService;
	private final UserRestValidator userRestValidator;

	@PostMapping("/sddrs/{sddrId}/agents")
	@PreAuthorize("hasAuthority('CREATE_AGENT')")
	public ResponseEntity<SddrAgentDTO> createSddrAgent(@PathVariable Integer sddrId,
			@RequestBody SddrAgentDTO dto) {
		userRestValidator.validateUserCni(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(sddrAgentService.createSddrAgent(sddrId, dto));
	}

	@PutMapping("/sddrs/{sddrId}/agents/{agentId}")
	@PreAuthorize("hasAuthority('CREATE_AGENT')")
	public ResponseEntity<SddrAgentDTO> updateSddrAgent(@PathVariable Integer sddrId,
			@PathVariable String agentId, @RequestBody SddrAgentDTO dto) {
		userRestValidator.validateUserCni(dto);
		return ResponseEntity.ok(sddrAgentService.updateSddrAgent(sddrId, agentId, dto));
	}

	@GetMapping("/sddrs/{sddrId}/agents/{agentId}")
	public ResponseEntity<SddrAgentDTO> retrieveSddrAgent(@PathVariable Integer sddrId,
			@PathVariable String agentId) {
		return ResponseEntity.ok(sddrAgentService.retrieveSddrAgent(sddrId, agentId));
	}

	@PutMapping("/sddrs/{sddrId}/agents")
	public ResponseEntity<PagedResults<SddrAgentPageDTO>> retrieveSddrAgents(
			@PathVariable Integer sddrId,
			@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) SddrAgentCriteriaDTO criteria) {
		if (criteria == null) {
			criteria = new SddrAgentCriteriaDTO();
		}
		criteria.setSddrId(sddrId);
		return ResponseEntity.ok(sddrAgentService.retrieveAllSddrAgents(criteria, sortColumn, order, pageIndex, pageSize));
	}
}