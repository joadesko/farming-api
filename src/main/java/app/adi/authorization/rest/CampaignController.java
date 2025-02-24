package app.adi.authorization.rest;

import app.adi.authorization.dto.BaseCampaignDTO;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "campaign API")
@RequestMapping
public class CampaignController {
	private final CampaignService campaignService;
	@Operation(
			summary = "Create campaign",
			description = "This operation creates campaign",
			responses = {
					@ApiResponse(responseCode = "201", description = "Campaign has created"),
					@ApiResponse(responseCode = "500", description = "Technical error")
			}
	)
	@PostMapping("/campaigns")
	public ResponseEntity<CampaignDTO> createCampaign(@RequestBody CampaignDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.campaignService.createCampaign(dto));
	}

	@PutMapping("/campaigns/{campaignId}")
	public ResponseEntity<CampaignDTO> updateCampaign(@PathVariable Integer campaignId, @RequestBody CampaignDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.updateCampaign(campaignId, dto));
	}
	
	@GetMapping("/campaigns/opened")
	public ResponseEntity<List<BaseCampaignDTO>> retrieveOpenedCampaigns() {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getOpenedCampaigns());
	}
	
	@GetMapping("/campaigns")
	public ResponseEntity<List<CampaignDTO>> retrieveCampaigns() {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getCampaigns());
	}

}
