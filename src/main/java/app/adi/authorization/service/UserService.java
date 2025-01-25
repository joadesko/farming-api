package app.adi.authorization.service;

import app.adi.authorization.constant.ProfileCodeConstant;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.ProfileEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import app.adi.authorization.mapper.UserMapper;
import app.adi.authorization.repository.ProfileRepository;
import app.adi.authorization.repository.UserProfileRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileRepository profileRepository;
	
	
	public UserDTO createAdmin(UserDTO userDTO) {
		UserEntity userEntity = UserMapper.toUser(userDTO);
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.user(userEntity)
				.profile(this.getProfileByProfileCode(ProfileCodeConstant.ADMIN))
				.build();
		this.userProfileRepository.save(userProfileEntity);
		log.info("User admin created: userId [{}]", userEntity.getUserId());
		return UserMapper.toUserDTO(userEntity);
	}
	
	public UserDTO createAgent(UserDTO userDTO) {
		UserEntity userEntity = UserMapper.toUser(userDTO);
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.user(userEntity)
				.profile(this.getProfileByProfileCode(ProfileCodeConstant.AGENT))
				.build();
		this.userProfileRepository.save(userProfileEntity);
		log.info("User agent created: userId [{}]", userEntity.getUserId());
		return UserMapper.toUserDTO(userEntity);
	}
	
	public UserDTO createProducer(UserDTO userDTO) {
		UserEntity userEntity = this.saveProducer(userDTO);
		log.info("User producer created: userId [{}]", userEntity.getUserId());
		return UserMapper.toUserDTO(userEntity);
	}
	
	public List<UserDTO> createProducers(List<UserDTO> userDTOList) {
		List<UserDTO> producersList = new ArrayList<>();
		for (UserDTO userDTO : userDTOList) {
			UserEntity userEntity = this.saveProducer(userDTO);
			producersList.add(UserMapper.toUserDTO(userEntity));
		}
		return producersList;
	}
	
	public List<UserDTO> getAgents() {
		log.info("Retrieving all agents");
		return userRepository.getAllUserByProfileCode(ProfileCodeConstant.AGENT);
	}
	public List<UserDTO> getProducers() {
		log.info("Retrieving all producers");
		return userRepository.getAllUserByProfileCode(ProfileCodeConstant.PRODUCER);
	}
	
	private UserEntity saveProducer(UserDTO userDTO) {
		UserEntity userEntity = UserMapper.toUser(userDTO);
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.user(userEntity)
				.profile(this.getProfileByProfileCode(ProfileCodeConstant.PRODUCER))
				.build();
		this.userProfileRepository.save(userProfileEntity);
		return userEntity;
	}
	private ProfileEntity getProfileByProfileCode(String profileCode) {
		return this.profileRepository.findByProfileCode(profileCode);
	}
}
