package app.adi.compas.rest.mobile;

import app.adi.compas.dto.CropDTO;
import app.adi.compas.service.CropService;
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
@Tag(name = "Crop API")
public class MobileCropController {
	private final CropService cropService;
	
	@GetMapping("/mobile/crops")
	public ResponseEntity<List<CropDTO>> retrieveCrops() {
		return ResponseEntity.status(HttpStatus.OK).body(this.cropService.getAllCrops());
	}

}
