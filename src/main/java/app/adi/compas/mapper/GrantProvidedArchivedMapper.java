package app.adi.compas.mapper;

import app.adi.compas.dto.GrantProvidedArchivedDTO;
import app.adi.compas.entity.GrantProvidedArchivedEntity;

public class GrantProvidedArchivedMapper {
	public static GrantProvidedArchivedDTO toDTO(GrantProvidedArchivedEntity entity) {
		return GrantProvidedArchivedDTO.builder()
				.grantResponseId(entity.getGrantResponseId())
				.providerId(entity.getProviderId())
				.producerFullName(entity.getProducerFullName())
				.latitude(entity.getLatitude())
				.longitude(entity.getLongitude())
				.date(entity.getProvidedDate())
				.build();
	}
	
	public static GrantProvidedArchivedEntity toEntity(GrantProvidedArchivedDTO dto) {
		return GrantProvidedArchivedEntity.builder()
				.grantResponseId(dto.getGrantResponseId())
				.providerId(dto.getProviderId())
				.producerFullName(dto.getProducerFullName())
				.latitude(dto.getLatitude())
				.longitude(dto.getLongitude())
				.providedDate(dto.getDate())
				.build();
	}
	
}
