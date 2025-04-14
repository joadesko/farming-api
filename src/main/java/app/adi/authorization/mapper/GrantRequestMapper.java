package app.adi.authorization.mapper;

import app.adi.authorization.dto.GrantRequestDTO;
import app.adi.authorization.dto.GrantRequestMobileDTO;
import app.adi.authorization.dto.RequestDataDTO;
import app.adi.authorization.entity.GrantRequestEntity;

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
	
	public static GrantRequestEntity toGrantRequestEntity(GrantRequestMobileDTO dto) {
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
	
	public static GrantRequestMobileDTO toGrantRequestMobileDTO(GrantRequestEntity entity) {
		return GrantRequestMobileDTO.builder()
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
