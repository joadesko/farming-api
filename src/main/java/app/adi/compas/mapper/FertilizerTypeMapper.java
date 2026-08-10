package app.adi.compas.mapper;

import app.adi.compas.dto.FertilizerTypeDTO;
import app.adi.compas.dto.mobile.MobileFertilizerDTO;
import app.adi.compas.dto.mobile.MobileFertilizerTypeDTO;
import app.adi.compas.entity.FertilizerTypeEntity;

public class FertilizerTypeMapper {
	public static FertilizerTypeDTO toFertilizerTypeDTO( FertilizerTypeEntity entity) {
		return FertilizerTypeDTO.builder()
				.id(entity.getId())
				.name(entity.getName())
				.build();
	}
	
	public static MobileFertilizerTypeDTO toMobileFertilizerTypeDTO( FertilizerTypeEntity entity) {
		return MobileFertilizerTypeDTO.builder()
				.fertilizerTypeId(entity.getId())
				.fertilizerTypeName(entity.getName())
				.fertilizers(entity.getFertilizers().stream()
						.map(fertilizerEntity -> MobileFertilizerDTO.builder()
								.id(fertilizerEntity.getId())
								.name(fertilizerEntity.getName())
								.unit(fertilizerEntity.getUnit())
								.build())
						.toList())
				.build();
	}
	
}
