package app.adi.compas.rest;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.ProducerPageDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.ProducerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.adi.compas.dto.AuthorizationUserDTO;
import app.adi.compas.dto.CreateParcelDTO;
import app.adi.compas.dto.FieldDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Producer API")
public class ProducerController {
	private final ProducerService producerService;
	
	@GetMapping("/producers")
	public ResponseEntity<PagedResults<ProducerPageDTO>> retrieveProducers(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all producers [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.producerService.retrieveProducers(sortColumn, order, pageIndex, pageSize));
	}

	@GetMapping("/producers/me/parcels")
	public ResponseEntity<List<FieldDTO>> listMyParcels(
	        @AuthenticationPrincipal AuthorizationUserDTO user) {
	    String producerId = user.getAccountDTO().getUserId();
	    return ResponseEntity.ok(producerService.listParcels(producerId));
	}
	
	@PostMapping("/producers/me/parcels")
	public ResponseEntity<FieldDTO> createMyParcel(
	        @AuthenticationPrincipal AuthorizationUserDTO user,
	        @RequestBody CreateParcelDTO dto) throws JsonProcessingException {
	    String producerId = user.getAccountDTO().getUserId();
	    FieldDTO parcel = producerService.createParcel(producerId, dto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(parcel);
	}

	
}
