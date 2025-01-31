package app.adi.authorization.rest;

import app.adi.authorization.dto.ProducerDTO;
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
			summary = "Create user",
			responses = {
					@ApiResponse(responseCode = "201", description = "User has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/users")
	public ResponseEntity<UserDTO> createUser(@RequestHeader("userType") Integer userType,  @RequestBody UserDTO userDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createUser(userDTO, userType));
	}
	@PutMapping("/users/{userId}")
	public ResponseEntity<UserDTO> updateUser(@PathVariable String userId, @RequestBody UserDTO userDTO) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.updateUser(userId, userDTO));
	}
	
	@GetMapping("/agents")
	public ResponseEntity<List<UserDTO>> retrieveAgents() {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getAgents());
	}
	
	@GetMapping("/producers")
	public ResponseEntity<List<UserDTO>> retrieveProducers() {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getProducers());
	}
	
	@GetMapping("/producers/{producerId}")
	public ResponseEntity<ProducerDTO> retrieveProducer(@PathVariable String producerId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getProducer(producerId));
	}
	
}
