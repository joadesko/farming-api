package app.adi.compas.mapper;

import app.adi.compas.dto.CampaignCompanyAllocationDTO;
import app.adi.compas.entity.CampaignCompanyAllocationEntity;

public class CampaignCompanyAllocationMapper {
	public static CampaignCompanyAllocationEntity toCampaignCompanyAllocationEntity(CampaignCompanyAllocationDTO dto) {
		return CampaignCompanyAllocationEntity.builder()
				.campaignCompanyAllocationId(dto.getCampaignCompanyAllocationId())
				.companyId(dto.getCompanyId())
				.campaignId(dto.getCampaignId())
				.allocationData(dto.getAllocationData())
				.build();
		
	}
	
	public static CampaignCompanyAllocationDTO toDTO(CampaignCompanyAllocationEntity entity) {
		return CampaignCompanyAllocationDTO.builder()
				.campaignCompanyAllocationId(entity.getCampaignCompanyAllocationId())
				.companyId(entity.getCompanyId())
				.campaignId(entity.getCampaignId())
				.allocationData(entity.getAllocationData())
				.build();
		
	}
}
