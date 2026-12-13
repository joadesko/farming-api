package app.adi.compas.rest;

import app.adi.compas.dto.CampaignDTO;
import app.adi.compas.dto.SubmissionCriteriaDTO;
import app.adi.compas.dto.SubmissionDTO;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.service.SubmissionService;
import io.swagger.v3.oas.annotations.Hidden;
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
@Hidden
public class SubmissionController {
	private final SubmissionService submissionService;
	@GetMapping("/submissions/campaigns")
	public ResponseEntity<List<CampaignDTO>> getSubmissionCampaign() {
		log.info("Retrieving all campaigns for submission page");
		return ResponseEntity.status(HttpStatus.OK).body(this.submissionService.getSubmissionCampaigns());
	}
	
	@PutMapping("/submissions")
	public ResponseEntity<PagedResults<SubmissionDTO>> retrieveSubmissions(@RequestParam(value = "pageIndex", defaultValue = "0") @Min(0) Integer pageIndex,
			@RequestParam(value = "pageSize", defaultValue = "10") @Min(1) @Max(100) Integer pageSize,
			@RequestBody SubmissionCriteriaDTO criteria) {
		log.info("Retrieving all submissions");
		return ResponseEntity.status(HttpStatus.OK).body(this.submissionService.retrieveSubmissions(criteria, pageIndex, pageSize));
	}
	
	@GetMapping("/submissions/{submissionId}")
	public ResponseEntity<SubmissionDTO> retrieveSubmission(@PathVariable String submissionId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.submissionService.retrieveSubmission(submissionId));
	}
}
