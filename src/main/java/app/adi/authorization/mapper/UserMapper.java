package app.adi.authorization.mapper;

import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.UserEntity;

public class UserMapper {
	public static UserEntity toUser(UserDTO userDTO) {
		return UserEntity.builder()
				.userId(userDTO.getUserId())
				.firstName(userDTO.getFirstName())
				.middleName(userDTO.getMiddleName())
				.lastName(userDTO.getLastName())
				.dateOfBirth(userDTO.getDateOfBirth())
				.placeOfBirth(userDTO.getPlaceOfBirth())
				.cni(userDTO.getCni())
				.contact(userDTO.getContact())
				.address(userDTO.getAddress())
				.created(userDTO.getCreated())
				.createdBy(userDTO.getCreatedBy())
				.updatedBy(userDTO.getUpdatedBy())
				.lastModified(userDTO.getLastModified())
				.organizationId(userDTO.getOrganizationId())
				.build();
	}
	
	public static UserDTO toUserDTO(UserEntity userEntity) {
		return UserDTO.builder()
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
				.updatedBy(userEntity.getUpdatedBy())
				.lastModified(userEntity.getLastModified())
				.organizationId(userEntity.getOrganizationId())
				.build();
		
	}
}
