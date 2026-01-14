package app.adi.compas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class DirectionAgentDTO extends UserDTO implements Serializable {
	@Serial private static final long serialVersionUID = 1L;
	private Integer directionId;
	private Integer agentTypeId;
	
	public DirectionAgentDTO(Integer directionId, String userId, String firstName, String lastName, LocalDate dateOfBirth, String placeOfBirth, String cni, ContactDTO contact, AddressDTO address, LocalDateTime createdOn, String createdBy, String updatedBy, LocalDateTime lastModified, Integer agentTypeId, Boolean accountLocked) {
		super(userId, firstName, lastName, dateOfBirth, placeOfBirth, cni, contact, address, createdOn, createdBy, updatedBy, lastModified, accountLocked);
		this.directionId = directionId;
		this.agentTypeId = agentTypeId;
	}
}
