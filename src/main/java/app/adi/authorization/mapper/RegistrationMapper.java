package app.adi.authorization.mapper;

import app.adi.authorization.dto.RegistrationDTO;
import app.adi.authorization.entity.RegistrationEntity;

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
