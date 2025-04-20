package app.adi.authorization.rest;

import app.adi.authorization.constant.UserSortedColumn;
import app.adi.authorization.dto.ProducerDTO;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.pagination.Order;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.service.UserService;
import app.adi.authorization.validation.UserRestValidator;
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

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "user API")
@RequestMapping
public class UserController {
	private final UserService userService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Create user",
			responses = {
					@ApiResponse(responseCode = "201", description = "User has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/users")
	public ResponseEntity<UserDTO> createUser(@RequestHeader("userType") Integer userType,  @RequestBody UserDTO userDTO) {
		this.userRestValidator.validateUserCni(userDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createUser(userDTO, userType));
	}
	@PutMapping("/users/{userId}")
	public ResponseEntity<UserDTO> updateUser(@PathVariable String userId, @RequestBody UserDTO userDTO) {
		this.userRestValidator.validateUserCni(userDTO);
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.updateUser(userId, userDTO));
	}
	
	@GetMapping("/agents")
	public ResponseEntity<PagedResults<UserDTO>> retrieveAgents(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME")UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all agents [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getAgents(sortColumn, order, pageIndex, pageSize));
	}
	
	@GetMapping("/producers")
	public ResponseEntity<PagedResults<ProducerDTO>> retrieveProducers(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME")UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all producers [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getProducers(sortColumn, order, pageIndex, pageSize));
	}
	
	@GetMapping("/suppliers")
	public ResponseEntity<PagedResults<UserDTO>> retrieveSuppliers(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME")UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all controllers [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getSuppliers(sortColumn, order, pageIndex, pageSize));
	}
	@GetMapping("/producers/{producerId}")
	public ResponseEntity<ProducerDTO> retrieveProducer(@PathVariable String producerId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getProducer(producerId));
	}
	
	@GetMapping("/users/{userId}")
	public ResponseEntity<UserDTO> retrieveUser(@PathVariable String userId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getUser(userId));
	}
	
	@GetMapping("/submissions/suppliers")
	public ResponseEntity<List<UserDTO>> retrieveAllSuppliers(){
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.getAllSuppliersForSubmission());
	}
	
}
