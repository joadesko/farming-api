package app.adi.compas.service;

import app.adi.compas.constant.GrantRequestResponseConstant;
import app.adi.compas.dto.*;
import app.adi.compas.entity.GrantRequestEntity;
import app.adi.compas.entity.GrantResponseEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.GrantResponseMapper;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
import app.adi.compas.validation.GrantRequestValidator;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
public class GrantResponseService {
	public static final String GRANTED = "g";
	public static final String GRANT_RESPONSE_ID = "r";
	private final GrantRequestValidator validator;
	private final GrantResponseRepository grantResponseRepository;
	private final GrantRequestRepository grantRequestRepository;
	private final String grantResponseKey;
	
	public GrantResponseService(GrantResponseRepository grantResponseRepository, GrantRequestRepository grantRequestRepository,
			GrantRequestValidator validator, @Value("${adi.grant-response-secret}") String grantResponseKey) {
		this.grantResponseRepository = grantResponseRepository;
		this.grantRequestRepository = grantRequestRepository;
		this.grantResponseKey = grantResponseKey;
		this.validator = validator;
	}
	
	@Transactional
	public MessageResponseDTO saveGrantRequestResponse(GrantResponseDTO dto) {
		if (dto.getGrantRequestId() == null || dto.getGrantRequestId().isBlank()) {
			throw new FunctionalValidationException("INVALID_REQUEST", "Identifiant de demande obligatoire");
		}
		GrantRequestEntity request = grantRequestRepository.lockById(dto.getGrantRequestId())
				.orElseThrow(() -> new NotFoundException("Demande introuvable"));
		validator.validateGrantRequestResponse(dto, request);
		dto.setId(UUID.randomUUID().toString());
		dto.setDate(LocalDateTime.now(ZoneOffset.UTC));
		dto.setProcessedBy(currentUserId());
		boolean approved = dto.getApproval() != null;
		GrantResponseEntity response = GrantResponseMapper.toGrantResponseEntity(dto);
		response.setProvided(false);
		if (approved) {
			response.setHash(buildGrantRequestResponseHash(dto));
		}
		grantResponseRepository.save(response);
		request.setValidated(approved);
		return new MessageResponseDTO(approved ? "Demande approuvée" : "Demande refusée");
	}

	public MobileGrantResponseDTO retrieveGrantRequestResponse(String grantRequestId) {
		return grantResponseRepository.findByGrantRequestId(grantRequestId)
				.map(GrantResponseMapper::toMobileGrantResponseDTO).orElse(null);
	}

	private String buildGrantRequestResponseHash(GrantResponseDTO dto) {
		SecretKey key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(grantResponseKey));
		// A QR code can be read by anyone. Keep personal information out of its payload.
		var token = Jwts.builder().claim(GRANT_RESPONSE_ID, dto.getId())
				.claim(GRANTED, GrantRequestResponseConstant.YES);
		for (GrantedFertilizerDTO fertilizer : dto.getApproval().getFertilizers()) {
			token.claim(fertilizer.getFertilizer().getId().toString(), fertilizer.getGrantedQuantity());
		}
		return token.signWith(key).compact();
	}

	private String currentUserId() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO().getUserId();
	}

	public List<MobileGrantResponseDTO> retrieveAllGrantResponses() {
		return grantResponseRepository.retrieveAllUserGrantResponses(currentUserId());
	}
}
