package app.adi.authorization.mapper;

import app.adi.authorization.dto.FertilizerDTO;
import app.adi.authorization.entity.FertilizerEntity;

public class FertilizerMapper {
	public static FertilizerDTO toFertilizerDTO(FertilizerEntity fertilizer) {
		return FertilizerDTO.builder()
				.id(fertilizer.getId())
				.name(fertilizer.getName())
				.description(fertilizer.getDescription())
				.fertilizerType(FertilizerTypeMapper.toFertilizerTypeDTO(fertilizer.getFertilizerType()))
				.build();
	}
	
	public static FertilizerEntity toFertilizerEntity(FertilizerDTO dto) {
		return FertilizerEntity.builder()
				.id(dto.getId())
				.name(dto.getName())
				.description(dto.getDescription())
				.fertilizerType(FertilizerTypeMapper.toFertilizerTypeEntity(dto.getFertilizerType()))
				.build();
	}
}
