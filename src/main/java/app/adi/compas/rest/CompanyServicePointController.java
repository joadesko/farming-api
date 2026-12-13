package app.adi.compas.rest;

import app.adi.compas.constant.CompanyServicePointSortedColumn;
import app.adi.compas.dto.CompanyCriteriaDTO;
import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.CompanyServicePointService;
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
@Tag(name = "Company service point API")
@Hidden
public class CompanyServicePointController {
	private final CompanyServicePointService companyServicePointService;
	
	@Operation(
			summary = "Handle company service point",
			responses = {
					@ApiResponse(responseCode = "201", description = "Company service point has been created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/company-service-points")
	public ResponseEntity<CompanyServicePointDTO> createCompanyServicePoint(@RequestBody CompanyServicePointDTO servicePointDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.companyServicePointService.createServicePoint(servicePointDTO));
	}
	@PutMapping("/company-service-points/{servicePointId}")
	public ResponseEntity<CompanyServicePointDTO> updateCompanyServicePoint(@PathVariable Integer servicePointId, @RequestBody CompanyServicePointDTO servicePointDTO) {
		return ResponseEntity.status(HttpStatus.OK).body(this.companyServicePointService.updateServicePoint(servicePointId, servicePointDTO));
	}
	
	
	@GetMapping("/company-service-points/{servicePointId}")
	public ResponseEntity<CompanyServicePointDTO> retrieveCompanyServicePoints(@PathVariable Integer servicePointId) {
		log.info("Retrieving company service point company [servicePointId= '{}']", servicePointId);
		return ResponseEntity.status(HttpStatus.OK).body(this.companyServicePointService.retrieveCompanyServicePoint(servicePointId));
	}
	
	
	@PutMapping("/company-service-points")
	public ResponseEntity<PagedResults<CompanyServicePointDTO>> retrieveAllServicePoints(@RequestParam(value = "sortColumn", defaultValue = "NAME") CompanyServicePointSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) CompanyCriteriaDTO companyCriteriaDTO) {
		log.info("Retrieving all suppliers companies [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.companyServicePointService.getAllCompanyServicePoints(companyCriteriaDTO, sortColumn, order, pageIndex, pageSize));
	}
	
}
