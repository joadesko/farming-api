package app.adi.authorization.mapper;

import app.adi.authorization.dto.ProducerDTO;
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
	public static ProducerDTO toProducerDTO(UserEntity userEntity) {
		return ProducerDTO.builder()
				.userId(userEntity.getUserId())
				.firstName(userEntity.getFirstName())
				.middleName(userEntity.getMiddleName())
				.lastName(userEntity.getLastName())
				.dateOfBirth(userEntity.getDateOfBirth())
				.placeOfBirth(userEntity.getPlaceOfBirth())
				.cni(userEntity.getCni())
				.contact(userEntity.getContact())
				.address(userEntity.getAddress())
				.created(userEntity.getCreated())
				.createdBy(userEntity.getCreatedBy())
				.lastModified(userEntity.getLastModified())
				.organizationId(userEntity.getOrganizationId())
				.build();
	}
}
