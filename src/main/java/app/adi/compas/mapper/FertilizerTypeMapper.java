package app.adi.compas.mapper;

import app.adi.compas.dto.FertilizerTypeDTO;
import app.adi.compas.entity.FertilizerTypeEntity;

public class FertilizerTypeMapper {
	public static FertilizerTypeDTO toFertilizerTypeDTO( FertilizerTypeEntity entity) {
		return FertilizerTypeDTO.builder()
				.id(entity.getId())
				.name(entity.getName())
				.build();
	}
	
}
