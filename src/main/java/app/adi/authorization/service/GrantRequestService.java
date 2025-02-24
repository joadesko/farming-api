package app.adi.authorization.service;

import app.adi.authorization.dto.GrantRequestDTO;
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
	
	public MessageResponseDTO saveGrantRequest(GrantRequestDTO grantRequestDTO) {
		log.info("Save Grant request");
		this.grantRequestRepository.save(GrantRequestMapper.toGrantRequestEntity(grantRequestDTO));
		return new MessageResponseDTO("Grant request successful saved!");
		
	}
	
}
