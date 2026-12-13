package app.adi.compas.rest;

import app.adi.compas.dto.CampaignCompanyAllocationDTO;
import app.adi.compas.service.CampaignCompanyAllocationService;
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
@Tag(name = "campaign Company Allocation API")
@Hidden
public class CampaignCompanyAllocationController {
	private final CampaignCompanyAllocationService campaignCompanyAllocationService;
	@PostMapping("/campaigns/company-allocation")
	public ResponseEntity<CampaignCompanyAllocationDTO> handleCampaignCompanyAllocation(@RequestBody CampaignCompanyAllocationDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.campaignCompanyAllocationService.handleCampaignCompanyAllocation(dto));
	}
	
	@GetMapping("/campaigns/{campaignId}/company-allocation/{companyId}")
	public ResponseEntity<CampaignCompanyAllocationDTO> retrieveCampaignCompanyAllocation(@PathVariable Integer campaignId, @PathVariable Integer companyId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignCompanyAllocationService.retrieveCampaignCompanyAllocation(campaignId, companyId));
	}
}
