package app.adi.compas.mapper;

import app.adi.compas.dto.ProducerDTO;
import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.entity.UserEntity;

public class ProducerMapper {
	public static UserEntity toUser(RegistrationDTO dto) {
		return UserEntity.builder()
				.firstName(dto.getData().getFirstName())
				.lastName(dto.getData().getLastName())
				.dateOfBirth(dto.getData().getDateOfBirth())
				.placeOfBirth(dto.getData().getPlaceOfBirth())
				.cni(dto.getData().getCni())
				.contact(dto.getData().getContact())
				.address(dto.getData().getAddress())
				.createdOn(dto.getStarted())
				.createdBy(dto.getAgentId())
				.lastModified(dto.getEnded())
				.build();
		
	}
	public static ProducerDTO toProducerDTO(UserEntity userEntity) {
		return ProducerDTO.builder()
				.userId(userEntity.getUserId())
				.firstName(userEntity.getFirstName())
				.lastName(userEntity.getLastName())
				.dateOfBirth(userEntity.getDateOfBirth())
				.placeOfBirth(userEntity.getPlaceOfBirth())
				.cni(userEntity.getCni())
				.contact(userEntity.getContact())
				.address(userEntity.getAddress())
				.createdOn(userEntity.getCreatedOn())
				.createdBy(userEntity.getCreatedBy())
				.updatedBy(userEntity.getUpdatedBy())
				.lastModified(userEntity.getLastModified())
				.build();
	}
}
