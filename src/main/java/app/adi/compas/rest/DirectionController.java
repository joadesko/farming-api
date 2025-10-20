package app.adi.compas.rest;

import app.adi.compas.constant.DirectionSortedColumn;
import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.DirectionService;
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
@Tag(name = "direction API")
public class DirectionController {
	private final DirectionService directionService;
	@PostMapping("/directions")
	public ResponseEntity<DirectionDTO> createDirection(@RequestBody DirectionDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.directionService.createDirection(dto));
	}
	
	@PutMapping("/directions/{directionId}")
	public ResponseEntity<DirectionDTO> updateDirection(@PathVariable Integer directionId, @RequestBody DirectionDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.updateDirection(directionId, dto));
	}
	
	@PutMapping("/directions")
	public ResponseEntity<PagedResults<DirectionDTO>> retrieveAllDirections(@RequestParam(value = "sortColumn", defaultValue = "ACRONYM") DirectionSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all company suppliers [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		return ResponseEntity.status(HttpStatus.OK).body(this.directionService.getAllDirections(sortColumn, order, pageIndex, pageSize));
	}
}
