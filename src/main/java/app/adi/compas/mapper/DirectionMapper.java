package app.adi.compas.mapper;

import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.entity.DirectionEntity;

public class DirectionMapper {
	public static DirectionDTO toDirectionDTO( DirectionEntity entity) {
		return DirectionDTO.builder()
				.id(entity.getId())
				.acronym(entity.getAcronym())
				.name(entity.getName())
				.contact(entity.getContact())
				.address(entity.getAddress())
				.build();
	}
	
	
}
