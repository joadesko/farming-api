package app.adi.compas.service;

import app.adi.compas.dto.AuthorizationUserDTO;
import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.mapper.GrantRequestMapper;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.ProducerRepository;
import app.adi.compas.validation.GrantRequestValidator;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class GrantRequestService {
	private final ProducerRepository producerRepository;
	private final GrantRequestRepository grantRequestRepository;
	private final GrantRequestValidator grantRequestValidator;
	
	@Transactional
	public MessageResponseDTO saveGrantRequest(MobileGrantRequestDTO dto) {
		dto.setId(UUID.randomUUID().toString());
		dto.setUserId(currentUserId());
		dto.setDate(LocalDateTime.now(ZoneOffset.UTC));
		// Serialize submissions for this producer so simultaneous retries cannot both pass validation.
		producerRepository.lockProducer(dto.getUserId()).orElseThrow(() ->
				new FunctionalValidationException("INVALID_PRODUCER", "Producteur introuvable"));
		grantRequestValidator.validateGrantRequest(dto);
		grantRequestRepository.save(GrantRequestMapper.toGrantRequestEntity(dto));
		return new MessageResponseDTO("Demande envoyée avec succès");
	}

	private String currentUserId() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO().getUserId();
	}

	public List<MobileGrantRequestDTO> retrieveAllGrantRequest() {
		return grantRequestRepository.findByUserId(currentUserId()).stream()
				.map(GrantRequestMapper::toGrantRequestMobileDTO).toList();
	}
}
