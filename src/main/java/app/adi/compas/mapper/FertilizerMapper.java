package app.adi.compas.mapper;

import app.adi.compas.dto.FertilizerDTO;
import app.adi.compas.entity.FertilizerEntity;

public class FertilizerMapper {
	public static FertilizerDTO toFertilizerDTO( FertilizerEntity fertilizerEntity) {
		return FertilizerDTO.builder()
				.id(fertilizerEntity.getId())
				.name(fertilizerEntity.getName())
				.unit(fertilizerEntity.getUnit())
				.fertilizerTypeId(fertilizerEntity.getFertilizerType().getId())
				.build();
	}
	
}
