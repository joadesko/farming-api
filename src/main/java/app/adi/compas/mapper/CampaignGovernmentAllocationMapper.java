package app.adi.compas.mapper;

import app.adi.compas.dto.CampaignGovernmentAllocationDTO;
import app.adi.compas.entity.CampaignGovernmentAllocationEntity;

public class CampaignGovernmentAllocationMapper {
	public static CampaignGovernmentAllocationEntity toCampaignGovernmentAllocationEntity(CampaignGovernmentAllocationDTO dto) {
		return CampaignGovernmentAllocationEntity.builder()
				.campaignGovernmentAllocationId(dto.getCampaignGovernmentAllocationId())
				.campaignId(dto.getCampaignId())
				.allocationData(dto.getAllocationData())
				.build();
		
	}
	
	public static CampaignGovernmentAllocationDTO toDTO(CampaignGovernmentAllocationEntity entity) {
		return CampaignGovernmentAllocationDTO.builder()
				.campaignGovernmentAllocationId(entity.getCampaignGovernmentAllocationId())
				.campaignId(entity.getCampaignId())
				.allocationData(entity.getAllocationData())
				.build();
		
	}
}
