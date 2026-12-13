package app.adi.compas.rest;

import app.adi.compas.dto.CampaignGovernmentAllocationDTO;
import app.adi.compas.service.CampaignGovernmentAllocationService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "campaign Government Allocation API")
@Hidden
public class CampaignGovernmentAllocationController {
	private final CampaignGovernmentAllocationService campaignGovernmentAllocationService;
	@PostMapping("/campaigns/government-allocation")
	public ResponseEntity<CampaignGovernmentAllocationDTO> handleCampaignGovernmentAllocation(@RequestBody CampaignGovernmentAllocationDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.campaignGovernmentAllocationService.handleCampaignGovernmentAllocation(dto));
	}
	
	@GetMapping("/campaigns/{campaignId}/government-allocation")
	public ResponseEntity<CampaignGovernmentAllocationDTO> retrieveCampaignGovernmentAllocation(@PathVariable Integer campaignId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignGovernmentAllocationService.retrieveCampaignGovernmentAllocation(campaignId));
	}
	
}
