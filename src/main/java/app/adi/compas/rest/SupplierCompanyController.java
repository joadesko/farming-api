package app.adi.compas.rest;

import app.adi.compas.constant.CompanySortedColumn;
import app.adi.compas.dto.CompanyCriteriaDTO;
import app.adi.compas.dto.CompanyDTO;
import app.adi.compas.dto.CompanyUserDTO;
import app.adi.compas.dto.SupplierCompanyDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.SupplierCompanyService;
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

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Supplier company API")
@Hidden 
public class SupplierCompanyController {
	private final SupplierCompanyService supplierCompanyService;
	private final UserRestValidator userRestValidator;
	
	@Operation(
			summary = "Handle supplier company",
			responses = {
					@ApiResponse(responseCode = "201", description = "Supplier company user has been created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/suppliers-companies")
	public ResponseEntity<CompanyDTO> createSupplierCompany(@RequestBody CompanyDTO company) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.supplierCompanyService.createSupplierCompany(company));
	}
	
	@PostMapping("/suppliers-companies-admin")
	public ResponseEntity<CompanyUserDTO> createSupplierCompanyAdmin(@RequestBody CompanyUserDTO companyAdmin) {
		this.userRestValidator.validateUserCni(companyAdmin);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.supplierCompanyService.createSupplierCompanyAdmin(companyAdmin));
	}
	
	@PutMapping("/suppliers-companies/{companyId}")
	public ResponseEntity<CompanyDTO> updateSupplierCompany(@PathVariable Integer companyId, @RequestBody CompanyDTO company) {
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.updateSupplierCompany(companyId, company));
	}
	
	@PutMapping("/suppliers-companies-admin/{adminId}")
	public ResponseEntity<CompanyUserDTO> updateSupplierCompanyAdmin(@PathVariable String adminId, @RequestBody CompanyUserDTO companyAdmin) {
		this.userRestValidator.validateUserCni(companyAdmin);
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.updateSupplierCompanyAdmin(adminId, companyAdmin));
	}
	
	
	@GetMapping("/suppliers-companies/{companyId}")
	public ResponseEntity<SupplierCompanyDTO> retrieveSupplierCompany(@PathVariable Integer companyId) {
		log.info("Retrieving supplier company [companyId= '{}']", companyId);
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.retrieveSupplierCompany(companyId));
	}
	
	@GetMapping("/suppliers-company")
	public ResponseEntity<SupplierCompanyDTO> retrieveCompanyDetail(@RequestHeader String userId) {
		log.info("Retrieving supplier company using userId [userId= '{}']", userId);
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.retrieveSupplierCompany(userId));
	}
	
	
	@PutMapping("/suppliers-companies")
	public ResponseEntity<PagedResults<CompanyDTO>> retrieveAllSuppliersCompanies(@RequestParam(value = "sortColumn", defaultValue = "COMPANY_NAME") CompanySortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) CompanyCriteriaDTO criteria) {
		log.info("Retrieving all suppliers companies [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.retrieveAllSuppliersCompanies(criteria, sortColumn, order, pageIndex, pageSize));
	}
	
	@GetMapping("/suppliers-companies-list")
	public ResponseEntity<List<CompanyDTO>> retrieveAllCompanies() {
		log.info("Retrieving all supplier companies. Use data on campaign company allocation page");
		return ResponseEntity.status(HttpStatus.OK).body(this.supplierCompanyService.retrieveAllSupplierCompanies());
	}
	
}
