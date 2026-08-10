package app.adi.compas.rest.mobile;

import app.adi.compas.dto.SddrDTO;
import app.adi.compas.service.SddrService;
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
@Tag(name = "Mobile Sddr API")
public class MobileSddrController {
	private final SddrService sddrService;
	
	@GetMapping("/mobile/sddrs")
	public ResponseEntity<List<SddrDTO>> retrieveAllSddrs() {
		log.info("Retrieving all sddrs for mobile application");
		return ResponseEntity.status(HttpStatus.OK).body(this.sddrService.retrieveAllSddrForMobile());
	}
	
}
