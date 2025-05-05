package app.adi.authorization.rest;

import app.adi.authorization.constant.CampaignSortedColumn;
import app.adi.authorization.dto.BaseCampaignDTO;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.dto.CampaignReceiptDTO;
import app.adi.authorization.dto.MobileCampaignDTO;
import app.adi.authorization.pagination.Order;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.service.CampaignService;
import app.adi.authorization.validation.CampaignValidator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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
	private final CampaignValidator campaignValidator;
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
		this.campaignValidator.validateCampaign(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.campaignService.createCampaign(dto));
	}

	@PutMapping("/campaigns/{campaignId}")
	public ResponseEntity<CampaignDTO> updateCampaign(@PathVariable Integer campaignId, @RequestBody CampaignDTO dto) {
		this.campaignValidator.validateCampaign(dto);
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.updateCampaign(campaignId, dto));
	}
	
	@GetMapping("/campaigns/opened")
	public ResponseEntity<List<BaseCampaignDTO>> retrieveOpenedCampaigns() {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getOpenedCampaigns());
	}
	
	@GetMapping("/campaigns")
	public ResponseEntity<PagedResults<CampaignDTO>> retrieveCampaigns(@RequestParam(value = "sortColumn", defaultValue = "NAME") CampaignSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize) {
		log.info("Retrieving all campaigns [sortColumn= '{}', order='{}', pageIndex={}, pageSize={}]", sortColumn, order, pageIndex, pageSize);
		
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getCampaigns(sortColumn, order, pageIndex, pageSize));
	}
	
	@GetMapping("/campaigns/{campaignId}")
	public ResponseEntity<CampaignDTO> retrieveUser(@PathVariable Integer campaignId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getCampaign(campaignId));
	}
	
	@GetMapping("/campaigns/receipts")
	public ResponseEntity<List<CampaignReceiptDTO>> retrieveCampaignReceipts() {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.retrieveCampaignReceipts());
		
	}
	
	@GetMapping("/campaigns/all")
	public ResponseEntity<List<MobileCampaignDTO>> retrieveAllCampaignsAndRelativeData() {
		return ResponseEntity.status(HttpStatus.OK).body(this.campaignService.getAllCampaignsAndRelativeData());
	}
	
}
