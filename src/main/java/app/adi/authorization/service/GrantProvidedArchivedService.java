package app.adi.authorization.service;

import app.adi.authorization.dto.GrantProvidedArchivedDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.entity.GrantProvidedArchivedEntity;
import app.adi.authorization.mapper.GrantProvidedArchivedMapper;
import app.adi.authorization.repository.GrantProvidedArchivedRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class GrantProvidedArchivedService {
	private final GrantProvidedArchivedRepository grantProvidedArchivedRepository;
	
	public MessageResponseDTO saveGrantProvideArchived(String grantResponseId, GrantProvidedArchivedDTO dto) {
		dto.setGrantResponseId(grantResponseId);
		GrantProvidedArchivedEntity entity = GrantProvidedArchivedMapper.toEntity(dto);
		this.grantProvidedArchivedRepository.save(entity);
		log.info("Save grant provided archived id : [{}]", entity.getId());
		return new MessageResponseDTO("grant provided archived saved successfully!");
	}
}
