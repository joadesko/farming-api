package app.adi.authorization.mapper;

import app.adi.authorization.dto.CropDTO;
import app.adi.authorization.entity.CropEntity;

public class CropMapper {
	public static CropDTO toCropDTO( CropEntity cropEntity) {
		return CropDTO.builder()
				.id(cropEntity.getId())
				.name(cropEntity.getName())
				.type(cropEntity.getType())
				.build();
	}
	
}
