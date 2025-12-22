package app.adi.compas.mapper;

import app.adi.compas.dto.SddrDTO;
import app.adi.compas.entity.SddrEntity;

public class SddrMapper {

	public static SddrDTO toDto(SddrEntity sddr) {
		return SddrDTO.builder()
				.id(sddr.getId())
				.name(sddr.getName())
				.contact(sddr.getContact())
				.address(sddr.getAddress())
				.departments(sddr.getDepartments())
				.build();
		
	}
	
}
