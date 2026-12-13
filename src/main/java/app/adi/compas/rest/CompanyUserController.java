package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.CompanyCriteriaDTO;
import app.adi.compas.dto.CompanyUserDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.CompanyUserService;
import app.adi.compas.validation.UserRestValidator;
import io.swagger.v3.oas.annotations.Hidden;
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
@Tag(name = "Company User API")
@Hidden
public class CompanyUserController {
	private final CompanyUserService companyUserService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Handle company users",
			responses = {
					@ApiResponse(responseCode = "201", description = "Company user has been created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/suppliers")
	public ResponseEntity<UserDTO> createSupplier(@RequestBody CompanyUserDTO companyUserDTO) {
		this.userRestValidator.validateUserCni(companyUserDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.companyUserService.createSupplier(companyUserDTO));
	}
	@PutMapping("/suppliers/{supplierId}")
	public ResponseEntity<UserDTO> updateSupplier(@PathVariable String supplierId, @RequestBody CompanyUserDTO companyUserDTO) {
		this.userRestValidator.validateUserCni(companyUserDTO);
		return ResponseEntity.status(HttpStatus.OK).body(this.companyUserService.updateSupplier(supplierId, companyUserDTO));
	}
	
	@GetMapping("/suppliers/{supplierId}")
	public ResponseEntity<CompanyUserDTO> retrieveSupplier(@PathVariable String supplierId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.companyUserService.getSupplier(supplierId));
	}
	
	@PutMapping("/suppliers")
	public ResponseEntity<PagedResults<CompanyUserDTO>> retrieveCompanySuppliers(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) CompanyCriteriaDTO companyCriteriaDTO) {
		log.info("Retrieving all company suppliers [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.companyUserService.getSuppliers(companyCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
	
}
