package app.adi.compas.service;

import app.adi.compas.dto.CreateParcelDTO;
import app.adi.compas.dto.DashboardDTO;
import app.adi.compas.dto.FieldDTO;
import app.adi.compas.dto.PointDTO;
import app.adi.compas.exception.FunctionalValidationException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.ProducerDTO;
import app.adi.compas.dto.ProducerPageDTO;
import app.adi.compas.dto.UpdateParcelDTO;
import app.adi.compas.dto.UpdateProducerDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.FieldMapper;
import app.adi.compas.mapper.ProducerMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.AccountRepository;
import app.adi.compas.repository.FieldRepository;
import app.adi.compas.repository.ProducerRepository;
import app.adi.compas.repository.UserRepository;
import app.adi.compas.validation.ParcelValidator;
import app.adi.compas.validation.UserRestValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class ProducerService {
	private final UserRepository userRepository;
	private final ProducerRepository producerRepository;
	private final FieldRepository fieldRepository;
	private final AccountRepository accountRepository;
	private final UserRestValidator userRestValidator;
	private final UserService userService;
	private final ObjectMapper objectMapper;
	
	
	public PagedResults<ProducerPageDTO> retrieveProducers(UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<ProducerPageDTO> producers = this.producerRepository.getAllProducers(PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(producers.getTotalElements(), producers.stream().toList());
	}
	
	public DashboardDTO dashboard() {
		return fieldRepository.dashboard();
	}

	public PagedResults<FieldDTO> pendingParcels(int pageIndex, int pageSize) {
		var page = fieldRepository.findByVerifiedFalse(PageRequest.of(pageIndex, pageSize, ASC, "id"));
		return new PagedResults<>(page.getTotalElements(), page.map(FieldMapper::toFieldDTO).getContent());
	}

	public FieldDTO updateParcel(String id, UpdateParcelDTO dto, String editorId) {
		var field = fieldRepository.lockParcel(id).orElseThrow(() -> new NotFoundException("Parcelle introuvable"));
		if (dto.name() == null || dto.name().isBlank()) {
			throw new FunctionalValidationException("INVALID_PARCEL", "Nom de parcelle obligatoire");
		}
		boolean changed = !dto.name().strip().equals(field.getName());
		if (dto.area() != null) {
			var points = ParcelValidator.boundary(dto.area());
			var current = field.getArea() == null ? List.<PointDTO>of() : field.getArea().stream().sorted(Comparator.comparingInt(PointDTO::getRank)).toList();
			if (!objectMapper.valueToTree(current).equals(objectMapper.valueToTree(points))) {
				field.setArea(new LinkedHashSet<>(points));
				field.setVerified(false);
				field.setVerifiedAt(null);
				field.setVerifiedBy(null);
				changed = true;
			}
		}
		if (changed) {
			field.setName(dto.name().strip());
			field.setUpdatedBy(editorId);
			field.setUpdatedAt(Instant.now());
		}
		return FieldMapper.toFieldDTO(field);
	}

	public FieldDTO verifyParcel(String id, String agentId) {
		fieldRepository.verifyParcel(id, agentId);
		return fieldRepository.findById(id).map(FieldMapper::toFieldDTO)
				.orElseThrow(() -> new NotFoundException("Parcelle introuvable"));
	}

	public ProducerDTO getProducer(String producerId) {
		if (!producerRepository.existsById(producerId)) {
			throw new NotFoundException("Producer not found");
		}
		log.info("Get producer with id [{}]", producerId);
		UserEntity userEntity = this.userRepository.findById(producerId).orElseThrow(() -> new NotFoundException("Producer not found"));
		ProducerDTO producerDTO = ProducerMapper.toProducerDTO(userEntity);
		producerDTO.setFields(this.fieldRepository.getFieldsByProducerId(producerDTO.getUserId()).stream().map(FieldMapper::toFieldDTO).collect(Collectors.toSet()));
		return producerDTO;
	}

	public ProducerDTO updateProducer(String producerId, UpdateProducerDTO dto, String editorId) {
		producerRepository.lockProducer(producerId)
				.orElseThrow(() -> new NotFoundException("Producteur introuvable"));
		if (dto.firstName() == null || dto.firstName().isBlank() || dto.lastName() == null || dto.lastName().isBlank()) {
			throw new FunctionalValidationException("INVALID_NAME", "Prénom et nom obligatoires");
		}
		if (dto.dateOfBirth() != null && dto.dateOfBirth().isAfter(LocalDate.now())) {
			throw new FunctionalValidationException("INVALID_BIRTH_DATE", "Date de naissance invalide");
		}

		var user = UserDTO.builder().userId(producerId).updatedBy(editorId)
				.firstName(dto.firstName().strip()).lastName(dto.lastName().strip())
				.dateOfBirth(dto.dateOfBirth()).placeOfBirth(dto.placeOfBirth())
				.cni(dto.cni() == null ? null : dto.cni().strip())
				.contact(dto.contact()).address(dto.address()).build();
		userRestValidator.validateUserCni(user);

		String mobile = dto.contact() == null ? null : dto.contact().getMainMobilePhone();
		if (mobile == null || mobile.isBlank()) {
			throw new FunctionalValidationException("INVALID_PHONE", "Numéro de téléphone obligatoire");
		}
		if (accountRepository.findByUserId(producerId).filter(a -> !mobile.equals(a.getUsername())).isPresent()) {
			throw new FunctionalValidationException("LOGIN_PHONE_LOCKED", "Le numéro de connexion ne peut pas être modifié ici");
		}
		if (accountRepository.findByUsername(mobile).filter(a -> !producerId.equals(a.getUserId())).isPresent()) {
			throw new FunctionalValidationException("PHONE_IN_USE", "Ce numéro est déjà utilisé");
		}
		userService.updateUser(user);
		return getProducer(producerId);
	}

	public List<FieldDTO> listParcels(String producerId) {
    return fieldRepository.getFieldsByProducerId(producerId).stream()
            .map(FieldMapper::toFieldDTO)
            .toList();
}

	public FieldDTO createParcel(String producerId, CreateParcelDTO dto)
	        throws JsonProcessingException {
	    if (!producerRepository.existsById(producerId)) {
	        throw new NotFoundException("Producteur introuvable");
	    }
	
	    String id;
	    try {
	        id = UUID.fromString(dto.uuid() == null ? "" : dto.uuid()).toString();
	    } catch (IllegalArgumentException e) {
	        throw new FunctionalValidationException(
	                "INVALID_PARCEL", "Identifiant de parcelle invalide");
	    }
	
	    if (dto.name() == null || dto.name().isBlank()
	            || dto.area() == null || dto.area().size() < 3
	            || dto.area().stream().anyMatch(point ->
	                    point == null || point.getRank() < 1
	                    || !(Math.abs(point.getLat()) <= 90 && Math.abs(point.getLon()) <= 180))
	            || dto.area().stream().map(PointDTO::getRank).distinct().count() != dto.area().size()) {
	        throw new FunctionalValidationException(
	                "INVALID_PARCEL", "Nom ou limite de parcelle invalide");
	    }
	
	    String name = dto.name().strip();
	    var byRank = Comparator.comparingInt(PointDTO::getRank);
	    var points = dto.area().stream().sorted(byRank).toList();
	    fieldRepository.insertParcel(id, name, objectMapper.writeValueAsString(points), producerId);
	
	    // An identical retry returns the parcel already saved for this producer.
	    FieldDTO saved = fieldRepository.findById(id)
	            .filter(field -> producerId.equals(field.getProducerId()))
	            .map(FieldMapper::toFieldDTO)
	            .orElseThrow(ProducerService::parcelIdInUse);
	
	    if (!name.equals(saved.getName()) || saved.getArea() == null
	            || !objectMapper.valueToTree(points).equals(
	                    objectMapper.valueToTree(saved.getArea().stream().sorted(byRank).toList()))) {
	        throw parcelIdInUse();
	    }
	    return saved;
	}
	
	private static FunctionalValidationException parcelIdInUse() {
	    return new FunctionalValidationException(
	            "PARCEL_ID_IN_USE", "Identifiant de parcelle déjà utilisé");
	}
	
}
