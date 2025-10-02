package app.adi.compas.service;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.CampaignCompanyAllocationDTO;
import app.adi.compas.entity.CampaignCompanyAllocationEntity;
import app.adi.compas.entity.CampaignEntity;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CampaignCompanyAllocationMapper;
import app.adi.compas.repository.CampaignCompanyAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.CompanyRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignCompanyAllocationService {
	private final CampaignCompanyAllocationRepository campaignCompanyAllocationRepository;
	private final CampaignRepository campaignRepository;
	private final CompanyRepository companyRepository;
	
	
	public CampaignCompanyAllocationDTO handleCampaignCompanyAllocation(CampaignCompanyAllocationDTO dto) {
		CampaignEntity campaignEntity = this.campaignRepository.findById(dto.getCampaignId()).orElseThrow(() -> new FunctionalValidationException(ValidationError.CAMPAIGN_NOT_FOUND.getCode(), ValidationError.CAMPAIGN_NOT_FOUND.getDefaultMessage()));
		CompanyEntity  companyEntity = this.companyRepository.findById(dto.getCompanyId()).orElseThrow(() -> new NotFoundException("company not found"));
		Optional<CampaignCompanyAllocationEntity> optionalEntity = this.campaignCompanyAllocationRepository.findCampaignCompanyAllocationByCampaignIdAndCompanyId(dto.getCampaignId(), dto.getCompanyId());
		if (optionalEntity.isPresent()) {
			CampaignCompanyAllocationEntity campaignCompanyAllocationEntity = optionalEntity.get();
			campaignCompanyAllocationEntity.setAllocationData(dto.getAllocationData());
			this.campaignCompanyAllocationRepository.save(campaignCompanyAllocationEntity);
		} else {
			dto.setCampaignId(campaignEntity.getCampaignId());
			dto.setCompanyId(companyEntity.getId());
			CampaignCompanyAllocationEntity entity = CampaignCompanyAllocationMapper.toCampaignCompanyAllocationEntity(dto);
			this.campaignCompanyAllocationRepository.save(entity);
		}
		return dto;
	}
	
	public CampaignCompanyAllocationDTO retrieveCampaignCompanyAllocation(Integer campaignId, Integer companyId) {
		CampaignCompanyAllocationEntity entity = this.campaignCompanyAllocationRepository.findCampaignCompanyAllocationByCampaignIdAndCompanyId(campaignId, companyId).orElse(new CampaignCompanyAllocationEntity());
		return CampaignCompanyAllocationMapper.toDTO(entity);
	}
	
}
