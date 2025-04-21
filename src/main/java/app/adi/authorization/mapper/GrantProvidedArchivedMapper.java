package app.adi.authorization.mapper;

import app.adi.authorization.dto.GrantProvidedArchivedDTO;
import app.adi.authorization.entity.GrantProvidedArchivedEntity;

public class GrantProvidedArchivedMapper {
	public static GrantProvidedArchivedDTO toDTO(GrantProvidedArchivedEntity entity) {
		return GrantProvidedArchivedDTO.builder()
				.grantResponseId(entity.getGrantResponseId())
				.grantRequestId(entity.getGrantRequestId())
				.providerId(entity.getProviderId())
				.producerFullName(entity.getProducerFullName())
				.producerId(entity.getProducerId())
				.latitude(entity.getLatitude())
				.longitude(entity.getLongitude())
				.date(entity.getProvidedDate())
				.build();
	}
	
	public static GrantProvidedArchivedEntity toEntity(GrantProvidedArchivedDTO dto) {
		return GrantProvidedArchivedEntity.builder()
				.grantResponseId(dto.getGrantResponseId())
				.grantRequestId(dto.getGrantRequestId())
				.providerId(dto.getProviderId())
				.producerFullName(dto.getProducerFullName())
				.producerId(dto.getProducerId())
				.latitude(dto.getLatitude())
				.longitude(dto.getLongitude())
				.providedDate(dto.getDate())
				.build();
	}
	
}
