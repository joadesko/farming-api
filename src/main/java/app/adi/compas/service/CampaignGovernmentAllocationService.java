package app.adi.compas.service;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.CampaignGovernmentAllocationDTO;
import app.adi.compas.entity.CampaignEntity;
import app.adi.compas.entity.CampaignGovernmentAllocationEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.mapper.CampaignGovernmentAllocationMapper;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignGovernmentAllocationService {
	private final CampaignGovernmentAllocationRepository campaignGovernmentAllocationRepository;
	private final CampaignRepository campaignRepository;
	
	public CampaignGovernmentAllocationDTO handleCampaignGovernmentAllocation(CampaignGovernmentAllocationDTO dto) {
		CampaignEntity campaignEntity = this.campaignRepository.findById(dto.getCampaignId()).orElseThrow(() -> new FunctionalValidationException(ValidationError.CAMPAIGN_NOT_FOUND.getCode(), ValidationError.CAMPAIGN_NOT_FOUND.getDefaultMessage()));
		Optional<CampaignGovernmentAllocationEntity> optionalEntity = this.campaignGovernmentAllocationRepository.findById(dto.getCampaignId());
		if (optionalEntity.isPresent()) {
			CampaignGovernmentAllocationEntity updatedCampaignGovernmentAllocationEntity = optionalEntity.get();
			updatedCampaignGovernmentAllocationEntity.setAllocationData(dto.getAllocationData());
			this.campaignGovernmentAllocationRepository.save(updatedCampaignGovernmentAllocationEntity);
		} else {
			dto.setCampaignId(campaignEntity.getCampaignId());
			CampaignGovernmentAllocationEntity entity = CampaignGovernmentAllocationMapper.toCampaignGovernmentAllocationEntity(dto);
			this.campaignGovernmentAllocationRepository.save(entity);
		}
		
		return dto;
	}
	
	public CampaignGovernmentAllocationDTO retrieveCampaignGovernmentAllocation(Integer campaignId) {
		CampaignGovernmentAllocationEntity entity = this.campaignGovernmentAllocationRepository.findById(campaignId).orElse(new CampaignGovernmentAllocationEntity());
		return CampaignGovernmentAllocationMapper.toDTO(entity);
	}
	
}
