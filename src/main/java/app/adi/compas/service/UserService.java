package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.ProfileEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.entity.UserProfileEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.UserMapper;
import app.adi.compas.repository.ProfileRepository;
import app.adi.compas.repository.SecurityFunctionRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class UserService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileRepository profileRepository;
	private final SecurityFunctionRepository securityFunctionRepository;
	
	
	public UserEntity createUser(UserDTO userDTO, ProfileCodeConstant profileCode, List<String> roles) {
		userDTO.setUserId(UUID.randomUUID().toString());
		UserEntity userEntity = UserMapper.toUser(userDTO);
		userEntity.setCreatedOn(LocalDateTime.now());
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.userId(userDTO.getUserId())
				.profile(this.getProfile(profileCode.name()))
				.securityFunctions(this.securityFunctionRepository.findByRoleIn(roles))
				.build();
		this.userProfileRepository.save(userProfileEntity);
        return userEntity;
	}
	public void updateUserAndRoles(UserDTO userDTO, ProfileCodeConstant profileCode, List<String> roles) {
		this.updateUser(userDTO);
		UserProfileEntity userProfileEntity = this.userProfileRepository.findByUserId(userDTO.getUserId()).orElseThrow(() -> new NotFoundException("User profile not found"));
		if (!profileCode.name().equals(userProfileEntity.getProfile().getProfileCode())) {
			userProfileEntity.setProfile(this.getProfile(profileCode.name()));
		}
		userProfileEntity.getSecurityFunctions().clear();
		userProfileEntity.getSecurityFunctions().addAll(this.securityFunctionRepository.findByRoleIn(roles));
		this.userProfileRepository.save(userProfileEntity);
	}
	
	public UserDTO updateUser(UserDTO userDTO) {
		UserEntity userEntity = userRepository.findById(userDTO.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));
		userEntity.setLastModified(LocalDateTime.now());
		userEntity.setFirstName(userDTO.getFirstName());
		userEntity.setLastName(userDTO.getLastName());
		userEntity.setCni(userDTO.getCni());
		userEntity.setAddress(userDTO.getAddress());
		userEntity.setContact(userDTO.getContact());
		userEntity.setUpdatedBy(userDTO.getUpdatedBy());
		userEntity.setDateOfBirth(userDTO.getDateOfBirth());
		userEntity.setPlaceOfBirth(userDTO.getPlaceOfBirth());
		this.userRepository.save(userEntity);
		return UserMapper.toUserDTO(userEntity);
	}
	
	private ProfileEntity getProfile(String profileCode) {
		return this.profileRepository.findByProfileCode(profileCode).orElseThrow(() -> new NotFoundException("Profile not found"));
	}
	
	public UserDTO retrieveUserProfileData(String userId) {
		UserEntity  user = this.userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
		return UserMapper.toUserDTO(user);
	}
	
	
}
