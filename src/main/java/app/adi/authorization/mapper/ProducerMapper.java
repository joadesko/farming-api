package app.adi.authorization.mapper;

import app.adi.authorization.dto.RegistrationDTO;
import app.adi.authorization.entity.UserEntity;

public class ProducerMapper {
	public static UserEntity toUser(RegistrationDTO dto) {
		return UserEntity.builder()
				.firstName(dto.getData().getFirstName())
				.middleName(dto.getData().getMiddleName())
				.lastName(dto.getData().getLastName())
				.dateOfBirth(dto.getData().getDateOfBirth())
				.placeOfBirth(dto.getData().getPlaceOfBirth())
				.cni(dto.getData().getCni())
				.contact(dto.getData().getContact())
				.address(dto.getData().getAddress())
				.created(dto.getStarted())
				.createdBy(dto.getAgentId())
				.lastModified(dto.getEnded())
				.organizationId(dto.getData().getOrganizationId())
				.build();
		
	}
}
