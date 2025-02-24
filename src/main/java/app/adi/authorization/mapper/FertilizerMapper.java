package app.adi.authorization.mapper;

import app.adi.authorization.dto.FertilizerDTO;
import app.adi.authorization.entity.FertilizerEntity;

public class FertilizerMapper {
	public static FertilizerDTO toFertilizerDTO( FertilizerEntity fertilizerEntity) {
		return FertilizerDTO.builder()
				.id(fertilizerEntity.getId())
				.name(fertilizerEntity.getName())
				.type(fertilizerEntity.getType())
				.unit(fertilizerEntity.getUnit())
				.build();
	}
	
}
