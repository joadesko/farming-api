package app.adi.authorization.mapper;

import app.adi.authorization.dto.FertilizerTypeDTO;
import app.adi.authorization.entity.FertilizerTypeEntity;

public class FertilizerTypeMapper {
	public static FertilizerTypeDTO toFertilizerTypeDTO(FertilizerTypeEntity fertilizerType) {
		return FertilizerTypeDTO.builder()
				.id(fertilizerType.getId())
				.name(fertilizerType.getName())
				.build();
	}
	
	public static FertilizerTypeEntity toFertilizerTypeEntity(FertilizerTypeDTO dto) {
		return FertilizerTypeEntity.builder()
				.id(dto.getId())
				.name(dto.getName())
				.build();
	}
}
