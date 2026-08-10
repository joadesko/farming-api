package app.adi.compas.mapper;

import app.adi.compas.dto.GrantRequestDTO;
import app.adi.compas.dto.RequestDataDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.entity.GrantRequestEntity;

public class GrantRequestMapper {
	public static GrantRequestDTO toGrantRequestDTO(GrantRequestEntity entity) {
		return GrantRequestDTO.builder()
				.id(entity.getId())
				.campaignId(entity.getCampaignId())
				.userId(entity.getUserId())
				.requestData(entity.getRequestData())
				.date(entity.getRequestDate())
				.build();
	}
	public static GrantRequestEntity toGrantRequestEntity(GrantRequestDTO dto) {
		return GrantRequestEntity.builder()
				.id(dto.getId())
				.campaignId(dto.getCampaignId())
				.userId(dto.getUserId())
				.requestDate(dto.getDate())
				.requestData(dto.getRequestData())
				.build();
	}
	
	public static GrantRequestEntity toGrantRequestEntity(MobileGrantRequestDTO dto) {
		return GrantRequestEntity.builder()
				.id(dto.getId())
				.campaignId(dto.getCampaignId())
				.userId(dto.getUserId())
				.requestDate(dto.getDate())
				.requestData(RequestDataDTO.builder()
						.claimedFertilizers(dto.getClaimedFertilizers())
						.claimedFields(dto.getClaimedFields())
						.fieldArea(dto.getFieldArea())
						.build())
				.build();
	}
	
	public static MobileGrantRequestDTO toGrantRequestMobileDTO(GrantRequestEntity entity) {
		return MobileGrantRequestDTO.builder()
				.id(entity.getId())
				.campaignId(entity.getCampaignId())
				.userId(entity.getUserId())
				.fieldArea(entity.getRequestData().getFieldArea())
				.claimedFertilizers(entity.getRequestData().getClaimedFertilizers())
				.claimedFields(entity.getRequestData().getClaimedFields())
				.date(entity.getRequestDate())
				.build();
	}
}
