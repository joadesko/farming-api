package app.adi.compas.mapper;

import app.adi.compas.dto.RegistrationDTO;
import app.adi.compas.entity.RegistrationEntity;

public class RegistrationMapper {
	public static RegistrationEntity toRegistrationEntity(RegistrationDTO registrationDTO, String registeredUser) {
		return RegistrationEntity.builder()
				.id(registrationDTO.getId())
				.type(registrationDTO.getType())
				.agentId(registrationDTO.getAgentId())
				.unfinished(registrationDTO.isUnfinished())
				.started(registrationDTO.getStarted())
				.ended(registrationDTO.getEnded())
				.registeredUser(registeredUser)
				.build();
	}
}
