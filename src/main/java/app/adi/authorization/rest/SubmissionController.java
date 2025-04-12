package app.adi.authorization.rest;

import app.adi.authorization.constant.UserSortedColumn;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.dto.SubmissionCriteriaDTO;
import app.adi.authorization.dto.SubmissionDTO;
import app.adi.authorization.pagination.Order;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.service.SubmissionService;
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
@Tag(name = "Submission API")
@RequestMapping
public class SubmissionController {
	private final SubmissionService submissionService;
	@GetMapping("/submissions/campaigns")
	public ResponseEntity<List<CampaignDTO>> getSubmissionCampaign() {
		log.info("Retrieving all campaigns for submission page");
		return ResponseEntity.status(HttpStatus.OK).body(this.submissionService.getSubmissionCampaigns());
	}
	
	@PostMapping("/submissions")
	public ResponseEntity<PagedResults<SubmissionDTO>> retrieveSubmissions(@RequestParam(value = "sortColumn", defaultValue = "FIRST_NAME") UserSortedColumn sortColumn,
			@RequestParam(value = "order", defaultValue = "ASC") Order order,
			@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody SubmissionCriteriaDTO criteria) {
		log.info("Retrieving all submissions");
		return ResponseEntity.status(HttpStatus.OK).body(this.submissionService.retrieveSubmissions(criteria, sortColumn, order, pageIndex, pageSize));
	}
}
