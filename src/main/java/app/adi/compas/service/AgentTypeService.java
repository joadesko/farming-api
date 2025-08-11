package app.adi.compas.service;

import app.adi.compas.dto.AgentTypeDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.AgentTypeMapper;
import app.adi.compas.repository.AgentTypeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class AgentTypeService {
	private final AgentTypeRepository agentTypeRepository;
	
	public List<AgentTypeDTO> findAllAgentTypes() {
		log.info("Find all Agent services");
		return this.agentTypeRepository.findAll().stream().map(AgentTypeMapper::toServiceDTO).toList();
	}
	
	
	public AgentTypeEntity findAgentTypeById(Integer agentTypeId) {
		return this.agentTypeRepository.findById(agentTypeId).orElseThrow(() -> new NotFoundException("Agent type not found"));
	}
	
}
