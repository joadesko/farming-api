package app.adi.compas.service;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.CampaignGovernmentAllocationDTO;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.mapper.CampaignGovernmentAllocationMapper;
import app.adi.compas.mapper.FertilizerTypeMapper;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.FertilizerTypeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignGovernmentAllocationService {
	private final CampaignGovernmentAllocationRepository campaignGovernmentAllocationRepository;
	private final CampaignRepository campaignRepository;
	private final FertilizerTypeRepository fertilizerTypeRepository;
	
	public CampaignGovernmentAllocationDTO handleCampaignGovernmentAllocation(CampaignGovernmentAllocationDTO dto) {
		if (dto.getCampaignId() == null || !campaignRepository.existsById(dto.getCampaignId())) {
			throw new FunctionalValidationException(ValidationError.CAMPAIGN_NOT_FOUND.getCode(),
					ValidationError.CAMPAIGN_NOT_FOUND.getDefaultMessage());
		}
		if (dto.getAllocationData() == null || dto.getAllocationData().isEmpty()) {
			throw new FunctionalValidationException("INVALID_ALLOCATION", "Sélectionnez au moins un type d’engrais");
		}
		var types = new HashSet<Integer>();
		for (var item : dto.getAllocationData()) {
			if (item == null || item.getFertilizerType() == null || item.getFertilizerType().getId() == null
					|| !types.add(item.getFertilizerType().getId())
					|| !validAmount(item.getSupplierPrice()) || !validAmount(item.getSubsidizedPrice())
					|| !validAmount(item.getSubsidyRate()) || !validAmount(item.getSellingUnitPrice())) {
				throw new FunctionalValidationException("INVALID_ALLOCATION", "Allocation invalide");
			}
			var type = fertilizerTypeRepository.findById(item.getFertilizerType().getId()).orElseThrow(() ->
					new FunctionalValidationException("INVALID_FERTILIZER", "Type d’engrais inconnu"));
			item.setFertilizerType(FertilizerTypeMapper.toFertilizerTypeDTO(type));
		}
		campaignGovernmentAllocationRepository.save(CampaignGovernmentAllocationMapper.toCampaignGovernmentAllocationEntity(dto));
		return dto;
	}

	private boolean validAmount(double value) {
		return Double.isFinite(value) && value >= 0;
	}

	public CampaignGovernmentAllocationDTO retrieveCampaignGovernmentAllocation(Integer campaignId) {
		return campaignGovernmentAllocationRepository.findById(campaignId)
				.map(CampaignGovernmentAllocationMapper::toDTO)
				.orElseGet(() -> CampaignGovernmentAllocationDTO.builder().campaignId(campaignId)
						.allocationData(List.of()).build());
	}
}
