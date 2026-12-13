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
import org.springframework.security.access.prepost.PreAuthorize;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Sddr API")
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

	@GetMapping("/sddr")
	public ResponseEntity<SddrDTO> retrieveSddrByUserId(@RequestHeader String userId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.retrieveSddrByUserId(userId));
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
	@PreAuthorize("hasAuthority('CREATE_SDDR')")
	public ResponseEntity<SddrUserDTO> createSddrSuperAdminUser(@PathVariable Integer sddrId, @RequestBody SddrUserDTO sddrAdminUser) {
		this.userRestValidator.validateUserCni(sddrAdminUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.sddrService.createSddrSuperAdminUser(sddrId, sddrAdminUser));
	}

	@PutMapping("/sddrs/{sddrId}/super-admin")
	@PreAuthorize("hasAuthority('CREATE_SDDR')")
	public ResponseEntity<SddrUserDTO> updateSddrAdminUser(@PathVariable Integer sddrId,
			@RequestBody SddrUserDTO sddrAdminUser) {
		this.userRestValidator.validateUserCni(sddrAdminUser);
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.updateSddrAdminUser(sddrId, sddrAdminUser));
	}

	@PostMapping("/sddrs/{sddrId}/admins")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> createSddrAdmin(@PathVariable Integer sddrId, @RequestBody SddrUserDTO sddrUser) {
		this.userRestValidator.validateUserCni(sddrUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.sddrService.createSddrAdmin(sddrId, sddrUser));
	}

	@GetMapping("/sddrs/{sddrId}/admins/{adminId}")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> retrieveSddrAdmin(@PathVariable Integer sddrId, @PathVariable String adminId) {
		return ResponseEntity.ok(this.sddrService.retrieveSddrAdmin(sddrId, adminId));
	}

	@PutMapping("/sddrs/{sddrId}/admins/{adminId}")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> updateSddrAdmin(@PathVariable Integer sddrId, @PathVariable String adminId,
			@RequestBody SddrUserDTO sddrUser) {
		this.userRestValidator.validateUserCni(sddrUser);
		return ResponseEntity.ok(this.sddrService.updateSddrAdmin(sddrId, adminId, sddrUser));
	}

	
}
