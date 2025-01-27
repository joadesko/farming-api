package app.adi.authorization.service;

import app.adi.authorization.constant.RegistrationTypeConstant;
import app.adi.authorization.constant.UserTypeConstant;
import app.adi.authorization.dto.RegistrationDTO;
import app.adi.authorization.entity.FieldEntity;
import app.adi.authorization.entity.RegistrationEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.exception.NotSupportedRegistrationTypeException;
import app.adi.authorization.mapper.FieldMapper;
import app.adi.authorization.mapper.ProducerMapper;
import app.adi.authorization.mapper.RegistrationMapper;
import app.adi.authorization.repository.FieldRepository;
import app.adi.authorization.repository.RegistrationRepository;
import app.adi.authorization.repository.UserProfileRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class RegistrationService {
	private final UserRepository userRepository;
	private final UserProfileRepository userProfileRepository;
	private final ProfileService profileService;
	private final FieldRepository fieldRepository;
	private final RegistrationRepository registrationRepository;
	
	public RegistrationDTO createRegistration(RegistrationDTO registrationDTO)  {
		if (RegistrationTypeConstant.PRODUCER == registrationDTO.getType()){
			log.info("Create producer and their fields");
			UserEntity userEntity = ProducerMapper.toUser(registrationDTO);
			userEntity.setUserId(UUID.randomUUID().toString());
			this.userRepository.save(userEntity);
			UserProfileEntity userProfileEntity = UserProfileEntity.builder()
					.user(userEntity)
					.profile(this.profileService.getProfileByUserType(UserTypeConstant.PRODUCER))
					.build();
			this.userProfileRepository.save(userProfileEntity);
			log.info("Producer has been created: producerId [{}]", userEntity.getUserId());
			log.info("Create producer's fields");
			if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())) {
				this.createFields(registrationDTO, userEntity);
			}
			
			log.info("Create registration");
			RegistrationEntity registrationEntity = RegistrationMapper.toRegistrationEntity(registrationDTO, userEntity.getUserId());
			this.registrationRepository.save(registrationEntity);
			log.info("Registration has been created: registration id [{}]", registrationEntity.getId());
			registrationDTO.getData().setUserId(userEntity.getUserId());
			return registrationDTO;
		} else {
			log.info("This type of registration is not supported");
			throw new NotSupportedRegistrationTypeException("Not supported registration type");
		}
		
	}
	
	@Transactional
	public RegistrationDTO updateRegistration(String registrationId, RegistrationDTO registrationDTO)  {
		Optional<RegistrationEntity> registrationEntityOptional = this.registrationRepository.findById(registrationId);
		if (registrationEntityOptional.isPresent()) {
			RegistrationEntity registrationEntity = registrationEntityOptional.get();
			UserEntity userEntity = ProducerMapper.toUser(registrationDTO);
			userEntity.setUserId(registrationEntity.getRegisteredUser());
			this.userRepository.save(userEntity);
			log.info("User has been updated: userId [{}]", userEntity.getUserId());
			if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())){
				this.fieldRepository.deleteByFieldOwner(userEntity.getUserId());
				this.createFields(registrationDTO, userEntity);
			}
			log.info("Update registration");
			registrationEntity.setStarted(registrationEntity.getStarted());
			registrationEntity.setEnded(registrationEntity.getEnded());
			registrationEntity.setUnfinished(registrationDTO.isUnfinished());
			this.registrationRepository.save(registrationEntity);
			log.info("Registration has been updated: registration id [{}]", registrationEntity.getId());
			registrationDTO.getData().setUserId(userEntity.getUserId());
			return registrationDTO;
		} else {
			throw new NotFoundException("Registration not found");
		}
		
	}
	
	private void createFields(RegistrationDTO registrationDTO, UserEntity userEntity) {
		List<FieldEntity> fieldEntities  = registrationDTO.getData().getFields()
				.stream().map(fieldDTO -> FieldMapper.toField(fieldDTO, userEntity.getUserId())).toList();
		this.fieldRepository.saveAll(fieldEntities);
		log.info("Producer producerId [{}] has {} fields", userEntity.getUserId(), fieldEntities.size());
	}
}
