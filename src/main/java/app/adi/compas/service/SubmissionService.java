package app.adi.compas.service;

import app.adi.compas.constant.SubmissionStatusConstant;
import app.adi.compas.dto.CampaignDTO;
import app.adi.compas.dto.SubmissionCriteriaDTO;
import app.adi.compas.dto.SubmissionDTO;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CampaignMapper;
import app.adi.compas.mapper.CropMapper;
import app.adi.compas.mapper.FertilizerMapper;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.CropRepository;
import app.adi.compas.repository.FertilizerRepository;
import app.adi.compas.repository.GrantRequestRepository;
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
	private final CropRepository cropRepository;
	private final FertilizerRepository fertilizerRepository;
	
	public List<CampaignDTO> getSubmissionCampaigns() {
		log.info("Retrieve all campaigns for submission page");
		return this.campaignRepository.findAll().stream().map(CampaignMapper::toCampaignDTO).toList();
	}
	
	public PagedResults<SubmissionDTO> retrieveSubmissions(SubmissionCriteriaDTO criteria, Integer pageIndex, Integer pageSize) {
		PageRequest pageRequest = PageRequest.of(pageIndex, pageSize, DESC, "requestDate");
		if (criteria.getSubmissionStatus() == null || SubmissionStatusConstant.ALL.equals(criteria.getSubmissionStatus())) {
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
		var submission = grantRequestRepository.retrieveSubmission(submissionId);
		if (submission == null) {
			throw new NotFoundException("Demande introuvable");
		}
		submission.setCrops(cropRepository.findAll().stream().map(CropMapper::toCropDTO).toList());
		submission.setFertilizers(fertilizerRepository.findAllWithFertilizerType().stream()
				.map(FertilizerMapper::toFertilizerDTO).toList());
		return submission;
	}
}
