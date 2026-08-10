package app.adi.compas.rest.mobile;

import app.adi.compas.dto.mobile.MobileFertilizerTypeDTO;
import app.adi.compas.service.FertilizerTypeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "Mobile Fertilizer API")
public class MobileFertilizerController {
	private final FertilizerTypeService fertilizerTypeService;
	
	@GetMapping("/mobile/fertilizers")
	public ResponseEntity<List<MobileFertilizerTypeDTO>> retrieveFertilizers() {
		log.info("Retrieving all fertilizers for mobile application");
		return ResponseEntity.status(HttpStatus.OK).body(this.fertilizerTypeService.getAllFertilizersForMobile());
	}
	
}
