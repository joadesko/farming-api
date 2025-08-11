package app.adi.compas.service;

import app.adi.compas.constant.RegistrationTypeConstant;
import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.entity.RegistrationEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotSupportedRegistrationTypeException;
import app.adi.compas.mapper.ProducerMapper;
import app.adi.compas.repository.FieldRepository;
import app.adi.compas.repository.RegistrationRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class RegistrationService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileService profileService;
	private final FieldRepository fieldRepository;
	private final RegistrationRepository registrationRepository;
	
	@Transactional
	public RegistrationDTO manageRegistration(RegistrationDTO registrationDTO)  {
		if (RegistrationTypeConstant.PRODUCER == registrationDTO.getType()){
			Optional<RegistrationEntity> registrationEntityOptional = this.registrationRepository.findById(registrationDTO.getId());
			return registrationEntityOptional.map(registrationEntity -> updateRegistration(registrationDTO, registrationEntity))
					.orElseGet(() -> this.createRegistration(registrationDTO));
		} else {
			log.info("This type of registration is not supported");
			throw new NotSupportedRegistrationTypeException("Not supported registration type");
		}
		
	}
	
	private RegistrationDTO createRegistration(RegistrationDTO registrationDTO) {
//		log.info("Create producer and their fields");
//		String userId = UUID.randomUUID().toString();
//		UserEntity userEntity = ProducerMapper.toUser(registrationDTO);
//		userEntity.setUserId(userId);
//		this.userRepository.save(userEntity);
//		UserProfileEntity userProfileEntity = UserProfileEntity.builder()
//				//.userId(userId)
//				.profile(this.profileService.getProfileByUserType(UserTypeConstant.PRODUCER))
//				.build();
//		this.userProfileRepository.save(userProfileEntity);
//		log.info("Producer has been created: producerId [{}]", userEntity.getUserId());
//		log.info("Create producer's fields");
////		if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())) {
////			this.createFields(registrationDTO, userEntity);
////		}
//
//		log.info("Create registration");
//		RegistrationEntity registrationEntity = RegistrationMapper.toRegistrationEntity(registrationDTO, userEntity.getUserId());
//		this.registrationRepository.save(registrationEntity);
//		log.info("Registration has been created: registration id [{}]", registrationEntity.getId());
//		registrationDTO.getData().setUserId(userEntity.getUserId());
		return registrationDTO;
	}
	
	private RegistrationDTO updateRegistration(RegistrationDTO registrationDTO, RegistrationEntity existingRegistrationEntity) {
		UserEntity userEntity = ProducerMapper.toUser(registrationDTO);
		userEntity.setUserId(existingRegistrationEntity.getRegisteredUser());
		this.userRepository.save(userEntity);
		log.info("User has been updated: userId [{}]", userEntity.getUserId());
		if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())){
			this.fieldRepository.deleteByFieldOwner(userEntity);
			//this.createFields(registrationDTO, userEntity);
		}
		log.info("Update registration");
		existingRegistrationEntity.setStarted(registrationDTO.getStarted());
		existingRegistrationEntity.setEnded(registrationDTO.getEnded());
		existingRegistrationEntity.setUnfinished(registrationDTO.isUnfinished());
		this.registrationRepository.save(existingRegistrationEntity);
		log.info("Registration has been updated: registration id [{}]", existingRegistrationEntity.getId());
		registrationDTO.getData().setUserId(userEntity.getUserId());
		return registrationDTO;
	}
	
//	private void createFields(RegistrationDTO registrationDTO, UserEntity userEntity) {
//		List<FieldEntity> fieldEntities  = registrationDTO.getData().getFields()
//				.stream().map(fieldDTO -> FieldMapper.toField(fieldDTO, userEntity)).toList();
//		this.fieldRepository.saveAll(fieldEntities);
//		log.info("Producer producerId [{}] has {} fields", userEntity.getUserId(), fieldEntities.size());
//	}

}
