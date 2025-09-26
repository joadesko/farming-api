package app.adi.compas.service;

import app.adi.compas.dto.CampaignCompanyAllocationDTO;
import app.adi.compas.entity.CampaignCompanyAllocationEntity;
import app.adi.compas.entity.CampaignEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CampaignCompanyAllocationMapper;
import app.adi.compas.repository.CampaignCompanyAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignCompanyAllocationService {
	private final CampaignCompanyAllocationRepository campaignCompanyAllocationRepository;
	private final CampaignRepository campaignRepository;
	
	
	public CampaignCompanyAllocationDTO createCampaignCompanyAllocation(CampaignCompanyAllocationDTO dto) {
		CampaignEntity campaignEntity = this.campaignRepository.findById(dto.getCampaignId()).orElseThrow(() -> new NotFoundException("campaign not found"));
		dto.setCampaignId(campaignEntity.getCampaignId());
		CampaignCompanyAllocationEntity entity = CampaignCompanyAllocationMapper.toCampaignCompanyAllocationEntity(dto);
		this.campaignCompanyAllocationRepository.save(entity);
		dto.setCampaignCompanyAllocationId(entity.getCampaignCompanyAllocationId());
		return dto;
	}
	
	public CampaignCompanyAllocationDTO updateCampaignCompanyAllocation(CampaignCompanyAllocationDTO dto) {
		CampaignCompanyAllocationEntity entity = this.campaignCompanyAllocationRepository.findById(dto.getCampaignCompanyAllocationId()).orElseThrow(() -> new NotFoundException("allocation data not found"));
		if (!Objects.equals(entity.getCampaignId(), dto.getCampaignId())) {
			throw new NotFoundException("campaign not found");
		}
		entity.setAllocationData(dto.getAllocationData());
		this.campaignCompanyAllocationRepository.save(entity);
		return dto;
	}
	
	public CampaignCompanyAllocationDTO retrieveCampaignCompanyAllocation(Integer campaignId) {
		CampaignCompanyAllocationEntity entity = this.campaignCompanyAllocationRepository.findCampaignCompanyAllocationEntitiesByCampaignId(campaignId).orElseThrow(() -> new NotFoundException("campaign not found"));
		return CampaignCompanyAllocationMapper.toDTO(entity);
	}
	
}
