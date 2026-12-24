package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.RegistrationTypeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.dto.FieldDTO;
import app.adi.compas.dto.PointDTO;
import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.ProducerEntity;
import app.adi.compas.entity.RegistrationEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.exception.NotSupportedRegistrationTypeException;
import app.adi.compas.mapper.RegistrationMapper;
import app.adi.compas.repository.FieldRepository;
import app.adi.compas.repository.ProducerRepository;
import app.adi.compas.repository.RegistrationRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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
	private final ObjectMapper objectMapper;
	private final UserService userService;
	private final FieldRepository fieldRepository;
	private final RegistrationRepository registrationRepository;
	private final ProducerRepository producerRepository;
	
	@Transactional
	public RegistrationDTO handleRegistration(RegistrationDTO registrationDTO)  {
		if (RegistrationTypeConstant.PRODUCER == registrationDTO.getType()){
			if (registrationDTO.getData() != null){
				registrationDTO.getData().setCreatedBy(registrationDTO.getAgentId());
				registrationDTO.getData().setUpdatedBy(registrationDTO.getAgentId());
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
			this.saveFields(registrationDTO, producerEntity.getProducerId());
		}

		log.info("Create registration");
		RegistrationEntity registrationEntity = RegistrationMapper.toRegistrationEntity(registrationDTO, producerEntity.getProducerId());
		this.registrationRepository.save(registrationEntity);
		log.info("Registration has been created: registration id [{}]", registrationEntity.getId());
		registrationDTO.getData().setUserId(producerEntity.getProducerId());
		return registrationDTO;
	}
	
	private RegistrationDTO updateRegistration(RegistrationDTO registrationDTO, RegistrationEntity existingRegistrationEntity) {
		if (!registrationDTO.getAgentId().equals(existingRegistrationEntity.getAgentId())) {
			throw new NotFoundException("Recensement introuvable");
		}
		registrationDTO.getData().setUserId(existingRegistrationEntity.getRegisteredUser());
		UserDTO producer = this.userService.updateUser(registrationDTO.getData());
		
		log.info("Producer has been updated: userId [{}]", producer.getUserId());
		if (CollectionUtils.isNotEmpty(registrationDTO.getData().getFields())){
			this.saveFields(registrationDTO, producer.getUserId());
		}
		log.info("Update registration");
		existingRegistrationEntity.setStarted(registrationDTO.getStarted());
		existingRegistrationEntity.setEnded(registrationDTO.getEnded());
		existingRegistrationEntity.setUnfinished(registrationDTO.isUnfinished());
		this.registrationRepository.save(existingRegistrationEntity);
		log.info("Registration has been updated: registration id [{}]", existingRegistrationEntity.getId());
		return registrationDTO;
	}
	
	private void saveFields(RegistrationDTO registrationDTO, String producerId) {
		for (FieldDTO field : registrationDTO.getData().getFields()) {
			if (field == null || field.getUuid() == null || field.getUuid().isBlank()) {
				throw new FunctionalValidationException("INVALID_PARCEL", "Identifiant de parcelle obligatoire");
			}
			if (field.getName() == null || field.getName().isBlank() || field.getArea() == null
					|| field.getArea().size() < 3 || field.getArea().stream().anyMatch(point ->
					point == null || point.getRank() < 1 || !(Math.abs(point.getLat()) <= 90 && Math.abs(point.getLon()) <= 180))
					|| field.getArea().stream().map(PointDTO::getRank).distinct().count() != field.getArea().size()) {
				throw new FunctionalValidationException("INVALID_PARCEL", "Nom ou limite de parcelle invalide");
			}
			try {
				int saved = fieldRepository.saveRegistrationField(field.getUuid(), field.getName(),
						objectMapper.writeValueAsString(field.getArea()), registrationDTO.getAgentId(), producerId);
				if (saved == 0) {
					throw new FunctionalValidationException("PARCEL_ID_IN_USE", "Identifiant de parcelle déjà utilisé");
				}
				var stored = fieldRepository.findById(field.getUuid()).orElseThrow();
				field.setProducerId(producerId);
				field.setCreatedAt(stored.getCreatedAt());
				field.setVerified(stored.isVerified());
				field.setVerifiedAt(stored.getVerifiedAt());
			} catch (JsonProcessingException e) {
				throw new FunctionalValidationException("INVALID_PARCEL", "Limite de parcelle invalide");
			}
		}
	}
}
