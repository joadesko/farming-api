package app.adi.compas.mapper;

import app.adi.compas.dto.CropDTO;
import app.adi.compas.entity.CropEntity;

public class CropMapper {
	public static CropDTO toCropDTO( CropEntity cropEntity) {
		return CropDTO.builder()
				.id(cropEntity.getId())
				.name(cropEntity.getName())
				.build();
	}
	
}
