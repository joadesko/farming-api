package app.adi.compas.mapper;

import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.entity.CompanyServicePointEntity;

public class CompanyServicePointMapper {
	public static CompanyServicePointDTO toDTO(CompanyServicePointEntity entity) {
		return CompanyServicePointDTO.builder()
				.servicePointId(entity.getId())
				.companyId(entity.getCompanyId())
				.name(entity.getName())
				.address(entity.getAddress())
				.build();
	}
	public static CompanyServicePointEntity toEntity(CompanyServicePointDTO dto) {
		return CompanyServicePointEntity.builder()
				.id(dto.getServicePointId())
				.companyId(dto.getCompanyId())
				.name(dto.getName())
				.address(dto.getAddress())
				.build();
	}
}
