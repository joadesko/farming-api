package app.adi.authorization.service;

import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.mapper.CampaignMapper;
import app.adi.authorization.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class SubmissionService {
	private final CampaignRepository campaignRepository;
	
	public List<CampaignDTO> getSubmissionCampaigns() {
		log.info("Retrieve all campaigns for submission page");
		return this.campaignRepository.findAll().stream().map(CampaignMapper::toCampaignDTO).toList();
	}
	


	

	
}
