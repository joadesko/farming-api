package app.adi.compas.mapper;

import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.entity.DirectionEntity;

public class DirectionMapper {
	public static DirectionDTO toDirectionDTO( DirectionEntity entity) {
		return DirectionDTO.builder()
				.directionId(entity.getId())
				.acronym(entity.getAcronym())
				.name(entity.getName())
				.regions(entity.getRegions())
				.contact(entity.getContact())
				.address(entity.getAddress())
				.build();
	}
	
	public static DirectionEntity toDirectionEntity( DirectionDTO dto) {
		return DirectionEntity.builder()
				.id(dto.getDirectionId())
				.acronym(dto.getAcronym())
				.name(dto.getName())
				.regions(dto.getRegions())
				.contact(dto.getContact())
				.address(dto.getAddress())
				.build();
	}
	
}
