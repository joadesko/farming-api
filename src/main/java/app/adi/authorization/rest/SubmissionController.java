package app.adi.authorization.rest;

import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.service.SubmissionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
