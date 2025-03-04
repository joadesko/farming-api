package app.adi.authorization.service;

import app.adi.authorization.dto.GrantRequestMobileDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.mapper.GrantRequestMapper;
import app.adi.authorization.repository.GrantRequestRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class GrantRequestService {
	private final GrantRequestRepository grantRequestRepository;
	
	public MessageResponseDTO saveGrantRequest(GrantRequestMobileDTO grantRequestMobileDTO) {
		log.info("Save Grant request from mobile grantRequestId : [{}]", grantRequestMobileDTO.getId());
		this.grantRequestRepository.save(GrantRequestMapper.toGrantRequestEntity(grantRequestMobileDTO));
		return new MessageResponseDTO("Grant request successful saved!");
		
	}
	
}
