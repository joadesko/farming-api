package app.adi.authorization.mapper;

import app.adi.authorization.dto.GrantRequestDTO;
import app.adi.authorization.entity.GrantRequestEntity;

public class GrantRequestMapper {
	public static GrantRequestDTO toGrantRequestDTO(GrantRequestEntity entity) {
		return GrantRequestDTO.builder()
				.id(entity.getId())
				.campaignId(entity.getCampaignId())
				.userId(entity.getUserId())
				.requestData(entity.getRequestData())
				.requestDate(entity.getRequestDate())
				.build();
	}
	public static GrantRequestEntity toGrantRequestEntity(GrantRequestDTO dto) {
		return GrantRequestEntity.builder()
				.id(dto.getId())
				.campaignId(dto.getCampaignId())
				.userId(dto.getUserId())
				.requestDate(dto.getRequestDate())
				.requestData(dto.getRequestData())
				.build();
	}
}
