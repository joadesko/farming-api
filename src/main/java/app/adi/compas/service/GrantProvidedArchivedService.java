package app.adi.compas.service;

import app.adi.compas.dto.GrantProvidedArchivedDTO;
import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.entity.GrantProvidedArchivedEntity;
import app.adi.compas.entity.GrantRequestEntity;
import app.adi.compas.entity.GrantResponseEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.GrantProvidedArchivedMapper;
import app.adi.compas.repository.GrantProvidedArchivedRepository;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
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
