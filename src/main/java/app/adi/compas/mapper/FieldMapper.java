package app.adi.compas.mapper;

import app.adi.compas.dto.FieldDTO;
import app.adi.compas.entity.FieldEntity;
import app.adi.compas.entity.UserProducerEntity;

public class FieldMapper {
	public static FieldEntity toField(FieldDTO fieldDTO, UserProducerEntity producerEntity) {
		return FieldEntity.builder()
				.id(fieldDTO.getUuid())
				.name(fieldDTO.getName())
				.area(fieldDTO.getArea())
				.verified(fieldDTO.isVerified())
				.fieldOwner(producerEntity)
				.build();
	}
	public static FieldDTO toFieldDTO(FieldEntity fieldEntity) {
		return FieldDTO.builder()
				.uuid(fieldEntity.getId())
				.name(fieldEntity.getName())
				.area(fieldEntity.getArea())
				.verified(fieldEntity.isVerified())
				.build();
	}
}
