package app.adi.authorization.service;

import app.adi.authorization.constant.GrantRequestResponseConstant;
import app.adi.authorization.dto.*;
import app.adi.authorization.entity.GrantResponseEntity;
import app.adi.authorization.mapper.GrantResponseMapper;
import app.adi.authorization.repository.GrantResponseRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
public class GrantResponseService {
	public static final String GRANTED = "granted";
	public static final String USER_ID = "userId";
	public static final String CIN = "cin";
	private final GrantResponseRepository grantResponseRepository;
	private final String grantResponseKey;
	
	public GrantResponseService(GrantResponseRepository grantResponseRepository,
			@Value("${adi.grant-response-secret}") String grantResponseKey) {
		this.grantResponseRepository = grantResponseRepository;
		this.grantResponseKey = grantResponseKey;
	}
	
	public MessageResponseDTO saveGrantRequestResponse(GrantResponseDTO grantResponseDTO) {
		String grantRequestResponseId = UUID.randomUUID().toString();
		grantResponseDTO.setId(grantRequestResponseId);
		grantResponseDTO.setDate(LocalDateTime.now());
		log.info("Save Grant request response grantRequestResponseId : [{}]", grantResponseDTO.getId());
		GrantResponseEntity grantResponseEntity = GrantResponseMapper.toGrantResponseEntity(grantResponseDTO);
		grantResponseEntity.setHash(this.buildGrantRequestResponseHash(grantResponseDTO));
		this.grantResponseRepository.save(grantResponseEntity);
		return new MessageResponseDTO("Grant request response successful saved!");
	}
	
	public GrantResponseMobileDTO retrieveGrantRequestResponse(String  grantRequestId) {
		log.info("Retrieve grant response with grantRequestId [{}]", grantRequestId);
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(grantRequestId);
		return grantResponseEntity.map(GrantResponseMapper::toGrantResponseMobileDTO).orElse(null);
	}
	
	private String buildGrantRequestResponseHash(GrantResponseDTO grantRequestMobileDTO) {
		String grantRequestResponse = GrantRequestResponseConstant.NO;
		Set<GrantedFertilizerDTO> fertilizers = Set.of();
		if (grantRequestMobileDTO.getApproval() != null) {
			grantRequestResponse = GrantRequestResponseConstant.YES;
			fertilizers = grantRequestMobileDTO.getApproval().getFertilizers();
		}
		SecretKey key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(this.grantResponseKey));
		Map<String, Object> claims = new HashMap<>();
		claims.put(CIN, grantRequestMobileDTO.getProducerCin());
		claims.put(USER_ID, grantRequestMobileDTO.getProducerId());
		claims.put(GRANTED, grantRequestResponse);
		for (GrantedFertilizerDTO fertilizer : fertilizers) {
			claims.put(String.valueOf(fertilizer.getFertilizerType()), fertilizer.getGrantedQuantity());
		}
		
		return Jwts.builder()
				.subject(grantRequestMobileDTO.getProducerFullName())
				.claims(claims)
				.signWith(key)
				.compact();
	}
	
	public List<GrantResponseMobileDTO> retrieveAllGrantResponses() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		AccountDTO accountDTO = ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO();
		log.info("Retrieve all grant responses for user [{}]", accountDTO.getUserId());
		var responseEntities = this.grantResponseRepository.retrieveAllUserGrantResponses(accountDTO.getUserId());
		return responseEntities.stream().map(GrantResponseMapper::toGrantResponseMobileDTO).toList();
	}
}
