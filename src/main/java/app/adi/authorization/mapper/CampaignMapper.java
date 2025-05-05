package app.adi.authorization.mapper;

import app.adi.authorization.dto.BaseCampaignDTO;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.dto.MobileCampaignDTO;
import app.adi.authorization.entity.CampaignEntity;

public class CampaignMapper {
	public static BaseCampaignDTO toBaseCampaignDTO(CampaignEntity campaign) {
		return BaseCampaignDTO.builder()
				.campaignId(campaign.getCampaignId())
				.name(campaign.getName())
				.description(campaign.getDescription())
				.startedOn(campaign.getStartedOn())
				.endedOn(campaign.getEndedOn())
				.build();
		
	}
	public static MobileCampaignDTO toMobileCampaignDTO(CampaignEntity campaign) {
		return MobileCampaignDTO.builder()
				.campaignId(campaign.getCampaignId())
				.name(campaign.getName())
				.description(campaign.getDescription())
				.startedOn(campaign.getStartedOn())
				.endedOn(campaign.getEndedOn())
				.build();
		
	}
	public static CampaignDTO toCampaignDTO(CampaignEntity campaign) {
		return CampaignDTO.builder()
				.campaignId(campaign.getCampaignId())
				.name(campaign.getName())
				.description(campaign.getDescription())
				.startedOn(campaign.getStartedOn())
				.endedOn(campaign.getEndedOn())
				.createdBy(campaign.getCreatedBy())
				.updatedBy(campaign.getUpdatedBy())
				.build();
		
	}
	public static CampaignEntity toCampaignEntity(CampaignDTO campaignDTO) {
		return CampaignEntity.builder()
				.campaignId(campaignDTO.getCampaignId())
				.name(campaignDTO.getName())
				.description(campaignDTO.getDescription())
				.startedOn(campaignDTO.getStartedOn())
				.endedOn(campaignDTO.getEndedOn())
				.createdBy(campaignDTO.getCreatedBy())
				.updatedBy(campaignDTO.getUpdatedBy())
				.build();
	}
}
