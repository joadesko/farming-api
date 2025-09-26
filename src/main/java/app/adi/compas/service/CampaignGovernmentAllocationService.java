package app.adi.compas.service;

import app.adi.compas.dto.CampaignGovernmentAllocationDTO;
import app.adi.compas.entity.CampaignEntity;
import app.adi.compas.entity.CampaignGovernmentAllocationEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CampaignGovernmentAllocationMapper;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignGovernmentAllocationService {
	private final CampaignGovernmentAllocationRepository campaignGovernmentAllocationRepository;
	private final CampaignRepository campaignRepository;
	
	public CampaignGovernmentAllocationDTO createCampaignGovernmentAllocation(CampaignGovernmentAllocationDTO dto) {
		CampaignEntity campaignEntity = this.campaignRepository.findById(dto.getCampaignId()).orElseThrow(() -> new NotFoundException("campaign not found"));
		dto.setCampaignId(campaignEntity.getCampaignId());
		CampaignGovernmentAllocationEntity entity = CampaignGovernmentAllocationMapper.toCampaignGovernmentAllocationEntity(dto);
		this.campaignGovernmentAllocationRepository.save(entity);
		dto.setCampaignGovernmentAllocationId(entity.getCampaignGovernmentAllocationId());
		return dto;
	}
	
	public CampaignGovernmentAllocationDTO updateCampaignGovernmentAllocation(CampaignGovernmentAllocationDTO dto) {
		CampaignGovernmentAllocationEntity entity = this.campaignGovernmentAllocationRepository.findById(dto.getCampaignGovernmentAllocationId()).orElseThrow(() -> new NotFoundException("allocation data not found"));
		if (!Objects.equals(entity.getCampaignId(), dto.getCampaignId())) {
			throw new NotFoundException("campaign not found");
		}
		entity.setAllocationData(dto.getAllocationData());
		this.campaignGovernmentAllocationRepository.save(entity);
		return dto;
	}
	
	public CampaignGovernmentAllocationDTO retrieveCampaignGovernmentAllocation(Integer campaignId) {
		CampaignGovernmentAllocationEntity entity = this.campaignGovernmentAllocationRepository.findCampaignGovernmentAllocationByCampaignId(campaignId).orElseThrow(() -> new NotFoundException("campaign not found"));
		return CampaignGovernmentAllocationMapper.toDTO(entity);
	}
	
}
