package app.adi.authorization.mapper;

import app.adi.authorization.dto.OrganizationDTO;
import app.adi.authorization.entity.OrganizationEntity;

public class OrganizationMapper {
	public static OrganizationEntity toOrganization(OrganizationDTO organizationDTO) {
		return OrganizationEntity.builder()
				.organizationName(organizationDTO.getOrganizationName())
				.logoUrl(organizationDTO.getLogoUrl())
				.address(organizationDTO.getAddress())
				.contact(organizationDTO.getContact())
				.webSite(organizationDTO.getWebSite())
				.build();
	}
	
	public static OrganizationDTO toOrganizationDTO(OrganizationEntity entity) {
		return OrganizationDTO.builder()
				.organizationId(entity.getOrganizationId())
				.organizationName(entity.getOrganizationName())
				.logoUrl(entity.getLogoUrl())
				.address(entity.getAddress())
				.contact(entity.getContact())
				.webSite(entity.getWebSite())
				.build();
	}
}
