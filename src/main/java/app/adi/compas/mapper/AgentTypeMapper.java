package app.adi.compas.mapper;

import app.adi.compas.dto.AgentTypeDTO;
import app.adi.compas.entity.AgentTypeEntity;

public class AgentTypeMapper {
	public static AgentTypeDTO toServiceDTO( AgentTypeEntity agentTypeEntity) {
		return AgentTypeDTO.builder()
				.id(agentTypeEntity.getId())
				.name(agentTypeEntity.getName())
				.build();
	}
	
}
