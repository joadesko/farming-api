package app.adi.authorization.service;

import app.adi.authorization.constant.ProfileCodeConstant;
import app.adi.authorization.dto.ProducerDTO;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.FieldEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.FieldMapper;
import app.adi.authorization.mapper.ProducerMapper;
import app.adi.authorization.mapper.UserMapper;
import app.adi.authorization.repository.FieldRepository;
import app.adi.authorization.repository.UserProfileRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileService profileService;
	private final FieldRepository fieldRepository;
	
	
	public UserDTO createUser(UserDTO userDTO, Integer userType) {
		UserEntity userEntity = UserMapper.toUser(userDTO);
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.user(userEntity)
				.profile(this.profileService.getProfileByUserType(userType))
				.build();
		this.userProfileRepository.save(userProfileEntity);
		log.info("User has been created: userId [{}]", userEntity.getUserId());
		return UserMapper.toUserDTO(userEntity);
	}
	
	public UserDTO updateUser(String userId, UserDTO userDTO) {
		Optional<UserEntity> userEntity = this.userRepository.findById(userId);
		if (userEntity.isPresent()) {
			userDTO.setUserId(userId);
			this.userRepository.save(UserMapper.toUser(userDTO));
			log.info("User has been updated: userId [{}]", userDTO.getUserId());
			return userDTO;
		}
		throw new NotFoundException("User not found");
	}
	
	public List<UserDTO> getAgents() {
		log.info("Retrieving all agents");
		return userRepository.getAllUserByProfileCode(ProfileCodeConstant.AGENT);
	}
	public List<UserDTO> getProducers() {
		log.info("Retrieving all producers");
		return userRepository.getAllUserByProfileCode(ProfileCodeConstant.PRODUCER);
	}
	
	public ProducerDTO getProducer(String producerId) {
		log.info("Get producer with id [{}]", producerId);
		UserEntity userEntity = this.userRepository.findById(producerId).orElseThrow(() -> new NotFoundException("Producer not found"));
		List<FieldEntity> fields = this.fieldRepository.findByFieldOwner(userEntity.getUserId());
		
		ProducerDTO producerDTO = ProducerMapper.toProducerDTO(userEntity);
		producerDTO.setFields(fields.stream().map(FieldMapper::toFieldDTO).toList());
		return producerDTO;
	}
	
}
