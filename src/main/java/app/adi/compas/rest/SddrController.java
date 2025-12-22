package app.adi.compas.rest;

import app.adi.compas.constant.SddrSortedColumn;
import app.adi.compas.dto.SddrDTO;
import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.SddrService;
import app.adi.compas.validation.UserRestValidator;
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
@Tag(name = "Sdde API")
public class SddrController {
	private final SddrService sddrService;
	private final UserRestValidator userRestValidator;
	
	@PutMapping("/sddrs")
	public ResponseEntity<PagedResults<SddrDTO>> retrieveSddrs(@RequestParam(value = "sortColumn", defaultValue = "NAME") SddrSortedColumn sortColumn,
			@RequestParam(value = "order") Order order,
			@RequestParam(value = "pageIndex") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all sddr [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.retrieveAllSddr(sortColumn, order, pageIndex, pageSize));
	}
	
	@GetMapping("/sddrs/{sddrId}")
	public ResponseEntity<SddrDTO> retrieveSddr(@PathVariable Integer sddrId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.retrieveSddr(sddrId));
	}
	@PutMapping("/sddrs/{sddrId}")
	public ResponseEntity<SddrDTO> updateSddr(@PathVariable Integer sddrId, @RequestBody SddrDTO sddrDTO) {
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.updateSddr(sddrId, sddrDTO));
	}
	@GetMapping("/sddrs/{sddrId}/super-admin")
	public ResponseEntity<SddrUserDTO> retrieveSddrSuperAdminUser(@PathVariable Integer sddrId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.retrieveSddrAdminUser(sddrId));
	}
	
	@PostMapping("/sddrs/{sddrId}/super-admin")
	public ResponseEntity<SddrUserDTO> createSddrSuperAdminUser(@PathVariable Integer sddrId, @RequestBody SddrUserDTO sddrAdminUser) {
		this.userRestValidator.validateUserCni(sddrAdminUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.sddrService.createSddrSuperAdminUser(sddrId, sddrAdminUser));
	}
	@PutMapping("/sddrs/super-admin")
	public ResponseEntity<SddrUserDTO> updateSddrAdminUser(@RequestBody SddrUserDTO sddrAdminUser) {
		this.userRestValidator.validateUserCni(sddrAdminUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.sddrService.updateSddrAdminUser(sddrAdminUser));
	}
	
}
