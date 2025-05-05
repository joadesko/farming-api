package app.adi.authorization.service;

import app.adi.authorization.constant.SubmissionStatusConstant;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.dto.SubmissionCriteriaDTO;
import app.adi.authorization.dto.SubmissionDTO;
import app.adi.authorization.mapper.CampaignMapper;
import app.adi.authorization.mapper.CropMapper;
import app.adi.authorization.mapper.FertilizerMapper;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.repository.CampaignRepository;
import app.adi.authorization.repository.CropRepository;
import app.adi.authorization.repository.FertilizerRepository;
import app.adi.authorization.repository.GrantRequestRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
public class SubmissionService {
	private final CampaignRepository campaignRepository;
	private final GrantRequestRepository grantRequestRepository;
	private final UserService userService;
	private final CropRepository cropRepository;
	private final FertilizerRepository fertilizerRepository;
	
	public List<CampaignDTO> getSubmissionCampaigns() {
		log.info("Retrieve all campaigns for submission page");
		return this.campaignRepository.findAll().stream().map(CampaignMapper::toCampaignDTO).toList();
	}
	
	public PagedResults<SubmissionDTO> retrieveSubmissions(SubmissionCriteriaDTO criteria, Integer pageIndex, Integer pageSize) {
		PageRequest pageRequest = PageRequest.of(pageIndex, pageSize, DESC, "requestDate");
		if (SubmissionStatusConstant.ALL.equals(criteria.getSubmissionStatus())) {
			Page<SubmissionDTO> submissions = this.grantRequestRepository.retrieveAllSubmissions(criteria.getCampaignId(), pageRequest);
			return new PagedResults<>(submissions.getTotalElements(), submissions.getContent());
		}
		if (SubmissionStatusConstant.APPROVED.equals(criteria.getSubmissionStatus())) {
			Page<SubmissionDTO> submissions = this.grantRequestRepository.retrieveApprovedSubmissions(criteria.getCampaignId(), pageRequest);
			return new PagedResults<>(submissions.getTotalElements(), submissions.getContent());
		}
		if (SubmissionStatusConstant.REJECT.equals(criteria.getSubmissionStatus())) {
			Page<SubmissionDTO> submissions = this.grantRequestRepository.retrieveRejectSubmissions(criteria.getCampaignId(), pageRequest);
			return new PagedResults<>(submissions.getTotalElements(), submissions.getContent());
		}
		return new PagedResults<>(0, List.of());
		
	}
	
	public SubmissionDTO retrieveSubmission(String submissionId) {
		var suppliers = this.userService.getAllSuppliersForSubmission();
		var crops = this.cropRepository.findAll().stream().map(CropMapper::toCropDTO).toList();
		var fertilizers = this.fertilizerRepository.findAll().stream().map(FertilizerMapper::toFertilizerDTO).toList();
		log.info("Retrieve submission [{}]", submissionId);
		var data = this.grantRequestRepository.retrieveSubmission(submissionId);
		data.setSuppliers(suppliers);
		data.setCrops(crops);
		data.setFertilizers(fertilizers);
		return data;
	}
}

