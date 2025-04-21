package app.adi.authorization.service;

import app.adi.authorization.dto.AccountDTO;
import app.adi.authorization.dto.AuthorizationUserDTO;
import app.adi.authorization.dto.GrantRequestMobileDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.mapper.GrantRequestMapper;
import app.adi.authorization.repository.GrantRequestRepository;
import app.adi.authorization.validation.GrantRequestValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class GrantRequestService {
	private final GrantRequestRepository grantRequestRepository;
	private final GrantRequestValidator grantRequestValidator;
	
	public MessageResponseDTO saveGrantRequest(GrantRequestMobileDTO grantRequestMobileDTO) {
		log.info("Validate grant request : [{}]", grantRequestMobileDTO.getId());
		this.grantRequestValidator.validateGrantRequest(grantRequestMobileDTO);
		log.info("Save Grant request from mobile grantRequestId : [{}]", grantRequestMobileDTO.getId());
		this.grantRequestRepository.save(GrantRequestMapper.toGrantRequestEntity(grantRequestMobileDTO));
		return new MessageResponseDTO("Grant request successful saved!");
		
	}
	public List<GrantRequestMobileDTO> retrieveAllGrantRequest() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		AccountDTO accountDTO = ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO();
		log.info("Retrieve all grant requests for user [{}]", accountDTO.getUserId());
		return this.grantRequestRepository.findByUserId(accountDTO.getUserId()).stream()
				.map(GrantRequestMapper::toGrantRequestMobileDTO).toList();
	}
	
}
