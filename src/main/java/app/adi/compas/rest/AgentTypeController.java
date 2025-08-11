package app.adi.compas.rest;

import app.adi.compas.dto.AgentTypeDTO;
import app.adi.compas.service.AgentTypeService;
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
@Tag(name = "Agent Type API")
public class AgentTypeController {
	private final AgentTypeService agentTypeService;
	
	@GetMapping("/agent-types")
	public ResponseEntity<List<AgentTypeDTO>> retrieveAgentTypes() {
		log.info("Retrieving all agent's services");
		return ResponseEntity.status(HttpStatus.OK).body(this.agentTypeService.findAllAgentTypes());
	}
}
