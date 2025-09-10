package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.RegistrationTypeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.FieldEntity;
import app.adi.compas.entity.ProducerEntity;
import app.adi.compas.entity.RegistrationEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.exception.NotSupportedRegistrationTypeException;
import app.adi.compas.mapper.FieldMapper;
import app.adi.compas.mapper.RegistrationMapper;
import app.adi.compas.repository.FieldRepository;
import app.adi.compas.repository.ProducerRepository;
import app.adi.compas.repository.RegistrationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class RegistrationService {
	private final UserService userService;
	private final FieldRepository fieldRepository;
	private final RegistrationRepository registrationRepository;
	private final ProducerRepository producerRepository;
	
	@Transactional
	public RegistrationDTO handleRegistration(RegistrationDTO registrationDTO)  {
		if (RegistrationTypeConstant.PRODUCER == registrationDTO.getType()){
			if (registrationDTO.getData() != null){
				Optional<RegistrationEntity> registrationEntityOptional = this.registrationRepository.findById(registrationDTO.getId());
				return registrationEntityOptional.map(registrationEntity -> updateRegistration(registrationDTO, registrationEntity))
						.orElseGet(() -> this.createRegistration(registrationDTO));
			} else {
				log.info("No producer data found in registration");
				throw new NotFoundException("No producer data found in registration");
			}
	
		} else {
			log.info("This type of registration is not supported");
			throw new NotSupportedRegistrationTypeException("Not supported registration type");
		}
		
	}
	
	private RegistrationDTO createRegistration(RegistrationDTO registrationDTO) {
		log.info("Create producer and their fields");
		UserEntity  userEntity = this.userService.createUser(registrationDTO.getData(), ProfileCodeConstant.PRODUCER, List.of(SecurityFunctionConstant.PRODUCER.name()));
		ProducerEntity  producerEntity = ProducerEntity.builder().producerId(userEntity.getUserId()).build();
		this.producerRepository.save(producerEntity);
		log.info("Producer has been created: producerId [{}]", producerEntity.getProducerId());
		log.info("Create producer's fields");
		if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())) {
			this.createFields(registrationDTO, producerEntity.getProducerId());
		}

		log.info("Create registration");
		RegistrationEntity registrationEntity = RegistrationMapper.toRegistrationEntity(registrationDTO, producerEntity.getProducerId());
		this.registrationRepository.save(registrationEntity);
		log.info("Registration has been created: registration id [{}]", registrationEntity.getId());
		registrationDTO.getData().setUserId(producerEntity.getProducerId());
		return registrationDTO;
	}
	
	private RegistrationDTO updateRegistration(RegistrationDTO registrationDTO, RegistrationEntity existingRegistrationEntity) {
		registrationDTO.getData().setUserId(existingRegistrationEntity.getRegisteredUser());
		UserDTO producer = this.userService.updateUser(registrationDTO.getData());
		
		log.info("Producer has been updated: userId [{}]", producer.getUserId());
		if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())){
			this.fieldRepository.deleteByProducerId(producer.getUserId());
			this.createFields(registrationDTO, producer.getUserId());
		}
		log.info("Update registration");
		existingRegistrationEntity.setStarted(registrationDTO.getStarted());
		existingRegistrationEntity.setEnded(registrationDTO.getEnded());
		existingRegistrationEntity.setUnfinished(registrationDTO.isUnfinished());
		this.registrationRepository.save(existingRegistrationEntity);
		log.info("Registration has been updated: registration id [{}]", existingRegistrationEntity.getId());
		return registrationDTO;
	}
	
	private void createFields(RegistrationDTO registrationDTO, String producerId) {
		List<FieldEntity> fieldEntities  = registrationDTO.getData().getFields()
				.stream().map(fieldDTO -> FieldMapper.toField(fieldDTO, producerId)).toList();
		this.fieldRepository.saveAll(fieldEntities);
		log.info("Producer producerId [{}] has {} fields", producerId, fieldEntities.size());
	}

}
