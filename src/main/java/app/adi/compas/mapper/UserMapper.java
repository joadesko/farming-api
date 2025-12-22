package app.adi.compas.mapper;

import app.adi.compas.dto.DirectionUserDTO;
import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.UserEntity;

public class UserMapper {
	public static UserEntity toUser(UserDTO userDTO) {
		return UserEntity.builder()
				.userId(userDTO.getUserId())
				.firstName(userDTO.getFirstName())
				.lastName(userDTO.getLastName())
				.dateOfBirth(userDTO.getDateOfBirth())
				.placeOfBirth(userDTO.getPlaceOfBirth())
				.cni(userDTO.getCni())
				.contact(userDTO.getContact())
				.address(userDTO.getAddress())
				.createdBy(userDTO.getCreatedBy())
				.updatedBy(userDTO.getUpdatedBy())
				.build();
	}
	
	public static UserDTO toUserDTO(UserEntity userEntity) {
		return UserDTO.builder()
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
	
	public static DirectionUserDTO toDirectionUserDTO(UserEntity userEntity) {
		return DirectionUserDTO.builder()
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
	
	public static SddrUserDTO toSddrUserDTO(UserEntity userEntity) {
		return SddrUserDTO.builder()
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
