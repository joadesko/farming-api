package app.adi.authorization.service;

import app.adi.authorization.dto.GrantProvidedArchivedDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.entity.GrantProvidedArchivedEntity;
import app.adi.authorization.entity.GrantRequestEntity;
import app.adi.authorization.entity.GrantResponseEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.GrantProvidedArchivedMapper;
import app.adi.authorization.repository.GrantProvidedArchivedRepository;
import app.adi.authorization.repository.GrantRequestRepository;
import app.adi.authorization.repository.GrantResponseRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class GrantProvidedArchivedService {
	private final GrantProvidedArchivedRepository grantProvidedArchivedRepository;
	private final GrantResponseRepository grantResponseRepository;
	private final GrantRequestRepository grantRequestRepository;
	
	
	public MessageResponseDTO saveGrantProvideArchived(String grantResponseId, GrantProvidedArchivedDTO dto) {
		GrantResponseEntity grantResponseEntity = grantResponseRepository.findById(grantResponseId).orElseThrow(() -> new NotFoundException("Response not found"));
		GrantRequestEntity  grantRequestEntity = this.grantRequestRepository.findById(grantResponseEntity.getGrantRequestId()).orElseThrow(() -> new NotFoundException("Request not found"));
		grantResponseEntity.setProvided(true);
		dto.setGrantResponseId(grantResponseId);
		GrantProvidedArchivedEntity grantProvidedArchivedEntity = GrantProvidedArchivedMapper.toEntity(dto);
		grantProvidedArchivedEntity.setGrantRequestId(grantRequestEntity.getId());
		grantProvidedArchivedEntity.setProducerId(grantRequestEntity.getUserId());
		this.grantProvidedArchivedRepository.save(grantProvidedArchivedEntity);
		log.info("Save grant provided archived id : [{}]", grantProvidedArchivedEntity.getId());
		log.info("Set provided value in grantResponse entity");
		grantResponseEntity.setProvided(true);
		grantResponseRepository.save(grantResponseEntity);
		return new MessageResponseDTO("grant provided archived saved successfully!");
	}
}
