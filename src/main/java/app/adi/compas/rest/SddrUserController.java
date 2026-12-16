package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.SddrUserCriteriaDTO;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Sddr User API")
public class SddrUserController {
	private final SddrService sddrService;
	private final UserRestValidator userRestValidator;

	@PostMapping("/sddrs/{sddrId}/users")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> createSddrUser(@PathVariable Integer sddrId,
			@RequestBody SddrUserDTO sddrUserDTO) {
		this.userRestValidator.validateUserCni(sddrUserDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.sddrService.createSddrAdmin(sddrId, sddrUserDTO));
	}

	@PutMapping("/sddrs/{sddrId}/users/{sddrUserId}")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> updateSddrUser(@PathVariable Integer sddrId,
			@PathVariable String sddrUserId, @RequestBody SddrUserDTO sddrUserDTO) {
		this.userRestValidator.validateUserCni(sddrUserDTO);
		return ResponseEntity.ok(this.sddrService.updateSddrAdmin(sddrId, sddrUserId, sddrUserDTO));
	}

	@GetMapping("/sddrs/{sddrId}/users/{sddrUserId}")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<SddrUserDTO> retrieveSddrUser(@PathVariable Integer sddrId,
			@PathVariable String sddrUserId) {
		return ResponseEntity.ok(this.sddrService.retrieveSddrUSer(sddrId, sddrUserId));
	}

	@PutMapping("/sddrs/{sddrId}/users")
	@PreAuthorize("hasAuthority('CREATE_SDDR_USER')")
	public ResponseEntity<PagedResults<SddrUserDTO>> retrieveSddrUsers(@PathVariable Integer sddrId,
			@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody(required = false) SddrUserCriteriaDTO criteria) {
		if (criteria == null) {
			criteria = new SddrUserCriteriaDTO();
		}
		criteria.setSddrId(sddrId);
		log.info("Retrieving all SDDR users [sddrId={}, sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]",
				sddrId, sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.ok(this.sddrService.retrieveAllSddrUsers(criteria, sortColumn, order, pageIndex, pageSize));
	}
}
