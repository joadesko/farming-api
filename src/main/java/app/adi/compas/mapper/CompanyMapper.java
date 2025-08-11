package app.adi.compas.mapper;

import app.adi.compas.dto.CompanyDTO;
import app.adi.compas.entity.CompanyEntity;

public class CompanyMapper {
	public static CompanyEntity toCompany(CompanyDTO companyDTO) {
		return CompanyEntity.builder()
				.id(companyDTO.getCompanyId())
				.name(companyDTO.getCompanyName())
				.registrationNumber(companyDTO.getRegistrationNumber())
				.address(companyDTO.getAddress())
				.contact(companyDTO.getContact())
				.build();
	}
	
	public static CompanyDTO toCompanyDTO(CompanyEntity entity) {
		return CompanyDTO.builder()
				.companyId(entity.getId())
				.companyName(entity.getName())
				.registrationNumber(entity.getRegistrationNumber())
				.address(entity.getAddress())
				.contact(entity.getContact())
				.build();
	}
}
