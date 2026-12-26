package app.adi.compas.mapper;

import app.adi.compas.dto.FieldDTO;
import app.adi.compas.entity.FieldEntity;

public class FieldMapper {
	public static FieldEntity toField(FieldDTO fieldDTO, String producerId) {
		return FieldEntity.builder()
				.id(fieldDTO.getUuid())
				.name(fieldDTO.getName())
				.area(fieldDTO.getArea())
				.verified(fieldDTO.isVerified())
				.producerId(producerId)
				.build();
	}
	public static FieldDTO toFieldDTO(FieldEntity fieldEntity) {
		return FieldDTO.builder()
				.uuid(fieldEntity.getId())
				.producerId(fieldEntity.getProducerId())
				.name(fieldEntity.getName())
				.area(fieldEntity.getArea())
				.verified(fieldEntity.isVerified())
				.createdAt(fieldEntity.getCreatedAt())
				.verifiedAt(fieldEntity.getVerifiedAt())
				.updatedAt(fieldEntity.getUpdatedAt())
				.build();
	}
}
