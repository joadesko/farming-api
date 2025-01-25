package app.adi.authorization.rest;

import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.service.UserService;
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
@Tag(name = "user API")
@RequestMapping
public class UserController {
	private final UserService userService;
	
	@Operation(
			summary = "Create Organization admin for organization",
			responses = {
					@ApiResponse(responseCode = "201", description = "Admin has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/admin")
	public ResponseEntity<UserDTO> createAdmin(@RequestBody UserDTO userDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createAdmin(userDTO));
	}
	
	@Operation(
			summary = "Create agent",
			description = "This operation create agent and return userDTO model",
			responses = {
					@ApiResponse(responseCode = "201", description = "Agent has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/agent")
	public ResponseEntity<UserDTO> createAgent(@RequestBody UserDTO userDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createAgent(userDTO));
	}
	
	@Operation(
			summary = "Create one producer",
			description = "This operation create agent and return userDTO model",
			responses = {
					@ApiResponse(responseCode = "201", description = "Producer has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/producer")
	public ResponseEntity<UserDTO> createProducer(@RequestBody UserDTO userDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createProducer(userDTO));
	}
	
	@Operation(
			summary = "Create list of producers",
			description = "This operation create agent and return userDTO model",
			responses = {
					@ApiResponse(responseCode = "201", description = "Producers have created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/producers")
	public ResponseEntity<List<UserDTO>> saveProducers(@RequestBody List<UserDTO> producers) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createProducers(producers));
	}
	
	@GetMapping("/agents")
	public ResponseEntity<List<UserDTO>> retrieveAgents() {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getAgents());
	}
	
	@GetMapping("/producers")
	public ResponseEntity<List<UserDTO>> retrieveProducers() {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getProducers());
	}
}
