package app.adi.authorization.mapper;

import app.adi.authorization.dto.FieldDTO;
import app.adi.authorization.entity.FieldEntity;

public class FieldMapper {
	public static FieldEntity toField(FieldDTO fieldDTO, String fieldOwner) {
		return FieldEntity.builder()
				.id(fieldDTO.getUuid())
				.name(fieldDTO.getName())
				.area(fieldDTO.getArea())
				.verified(fieldDTO.isVerified())
				.fieldOwner(fieldOwner)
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
