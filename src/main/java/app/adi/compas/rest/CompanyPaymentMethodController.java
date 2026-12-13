package app.adi.compas.rest;

import app.adi.compas.dto.CompanyCriteriaDTO;
import app.adi.compas.dto.CompanyPaymentMethodDTO;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.service.CompanyPaymentMethodService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Company payment Method  API")
@Hidden
public class CompanyPaymentMethodController {
	private final CompanyPaymentMethodService companyPaymentMethodService;
	
	
	@PostMapping("/company-payment-method")
	public ResponseEntity<CompanyPaymentMethodDTO> createCompanyPaymentMethods(@RequestBody CompanyPaymentMethodDTO companyPaymentMethodDTO) {
		if (CollectionUtils.isNotEmpty(companyPaymentMethodDTO.getPhoneNumbers())) {
			return ResponseEntity.status(HttpStatus.CREATED).body(this.companyPaymentMethodService.createCompanyPaymentMethod(companyPaymentMethodDTO));
		}
		throw new NotFoundException("References data not found");
	}
	
	@PutMapping("/company-payment-method/{companyPaymentMethodId}")
	public ResponseEntity<CompanyPaymentMethodDTO> updateCompanyPaymentMethods(@PathVariable Integer companyPaymentMethodId, @RequestBody CompanyPaymentMethodDTO companyPaymentMethodDTO) {
		return ResponseEntity.status(HttpStatus.OK).body(this.companyPaymentMethodService.updateCompanyPaymentMethod(companyPaymentMethodId, companyPaymentMethodDTO));
		
	}
	
	@DeleteMapping("/company-payment-method/{companyId}/{paymentMethodId}")
	public ResponseEntity<Void> deleteCompanyPaymentMethods(@PathVariable Integer companyId, @PathVariable Integer paymentMethodId) {
		this.companyPaymentMethodService.deleteCompanyPaymentMethod(companyId, paymentMethodId);
		return ResponseEntity.status(HttpStatus.OK).build();
	}
	
	
	@PutMapping("/company-payment-method")
	public ResponseEntity<List<CompanyPaymentMethodDTO>> retrieveCompanyPaymentMethods(@RequestBody CompanyCriteriaDTO criteriaDTO) {
		log.info("Retrieving all company payment methods]");
		return ResponseEntity.status(HttpStatus.OK).body(this.companyPaymentMethodService.retrieveAllCompanyPaymentMethods(criteriaDTO.getCompanyId()));
	}
	
}
