package app.adi.authorization.service;

import app.adi.authorization.constant.CampaignConstant;
import app.adi.authorization.dto.BaseCampaignDTO;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.entity.CampaignEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.CampaignMapper;
import app.adi.authorization.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignService {
	private final CampaignRepository campaignRepository;
	
	public CampaignDTO createCampaign(CampaignDTO campaignDTO) {
		CampaignEntity entity = CampaignMapper.toCampaignEntity(campaignDTO);
		this.campaignRepository.save(entity);
		log.info("Campaign created campaign id, name : [{}, {}]", entity.getCampaignId(), entity.getName());
		return CampaignMapper.toCampaignDTO(entity);
	}
	
	public List<CampaignDTO> getCampaigns() {
		log.info("Retrieve all campaigns");
		List<CampaignEntity> campaignEntities = this.campaignRepository.findAll();
		return campaignEntities.stream().map(CampaignMapper::toCampaignDTO).toList();
	}
	public List<BaseCampaignDTO> getOpenedCampaigns() {
		log.info("Retrieve all opened campaigns for mobile needs");
		List<CampaignEntity> campaignEntities = this.campaignRepository.findCampaignEntitiesByStatus(CampaignConstant.OPEN);
		return campaignEntities.stream().map(CampaignMapper::toBaseCampaignDTO).toList();
	}
	
	public CampaignDTO updateCampaign(Long campaignId, CampaignDTO campaignDTO)  {
		CampaignEntity campaign = this.campaignRepository.findById(campaignId)
				.orElseThrow(()->new NotFoundException("Campaign not found"));
		campaignDTO.setCampaignId(campaign.getCampaignId());
		this.campaignRepository.save(CampaignMapper.toCampaignEntity(campaignDTO));
		log.info("Campaign updated");
		return campaignDTO;
	}
	
}
