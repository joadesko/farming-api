package app.adi.authorization.mapper;

import app.adi.authorization.dto.OfficeDTO;
import app.adi.authorization.entity.OfficeEntity;

public class OfficeMapper {
	public static OfficeDTO toOfficeDTO( OfficeEntity entity) {
		return OfficeDTO.builder()
				.officeId(entity.getOfficeId())
				.officeName(entity.getOfficeName())
				.officeAddress(entity.getAddress())
				.build();
	}
	
}
