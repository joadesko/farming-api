package app.adi.authorization.service;

import app.adi.authorization.constant.ProfileCodeConstant;
import app.adi.authorization.constant.UserSortedColumn;
import app.adi.authorization.dto.ProducerDTO;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.FieldMapper;
import app.adi.authorization.mapper.ProducerMapper;
import app.adi.authorization.mapper.UserMapper;
import app.adi.authorization.pagination.Order;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.repository.UserProfileRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileService profileService;
	
	
	public UserDTO createUser(UserDTO userDTO, Integer userType) {
		userDTO.setUserId(UUID.randomUUID().toString());
		UserEntity userEntity = UserMapper.toUser(userDTO);
		userEntity.setCreated(LocalDateTime.now());
		this.userRepository.save(userEntity);
		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
				.userId(userDTO.getUserId())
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
			UserEntity updatedUserEntity = UserMapper.toUser(userDTO);
			updatedUserEntity.setLastModified(LocalDateTime.now());
			this.userRepository.save(updatedUserEntity);
			log.info("User has been updated: userId [{}]", userDTO.getUserId());
			return UserMapper.toUserDTO(updatedUserEntity);
		}
		throw new NotFoundException("User not found");
	}
	
	public PagedResults<UserDTO> getAgents(UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<UserDTO> agents = this.userRepository.getAllUserByProfileCode(ProfileCodeConstant.AGENT,
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		
		return new PagedResults<>(agents.getTotalElements(), agents.stream().toList());
	}
	
	public PagedResults<UserDTO> getSuppliers(UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<UserDTO> agents = this.userRepository.getAllUserByProfileCode(ProfileCodeConstant.CONTROLLER,
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		
		return new PagedResults<>(agents.getTotalElements(), agents.stream().toList());
	}
	
	public PagedResults<ProducerDTO> getProducers(UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<UserEntity> producers = this.userRepository.getAllProducersAndTheirFields(PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		List<ProducerDTO> producerDTOS = producers.getContent().stream().map(userEntity -> {
			ProducerDTO producerDTO = ProducerMapper.toProducerDTO(userEntity);
			producerDTO.setFields(userEntity.getFields().stream().map(FieldMapper::toFieldDTO).collect(Collectors.toSet()));
			return producerDTO;
		}).toList();
		return new PagedResults<>(producers.getTotalElements(), producerDTOS);
	}
	
	public ProducerDTO getProducer(String producerId) {
		log.info("Get producer with id [{}]", producerId);
		UserEntity userEntity = this.userRepository.findById(producerId).orElseThrow(() -> new NotFoundException("Producer not found"));
		ProducerDTO producerDTO = ProducerMapper.toProducerDTO(userEntity);
		producerDTO.setFields(userEntity.getFields().stream().map(FieldMapper::toFieldDTO).collect(Collectors.toSet()));
		return producerDTO;
	}
	
	public UserDTO getUser(String userId) {
		log.info("Get user with id [{}]", userId);
		UserEntity userEntity = this.userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
		return UserMapper.toUserDTO(userEntity);
	}
	
	public List<UserDTO> getAllSuppliersForSubmission() {
		return this.userRepository.getAllSuppliers(ProfileCodeConstant.CONTROLLER);
	}
	
}
