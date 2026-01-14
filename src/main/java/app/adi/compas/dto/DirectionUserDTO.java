package app.adi.compas.dto;

import app.adi.compas.constant.SecurityFunctionConstant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class DirectionUserDTO extends UserDTO implements Serializable {
	@Serial private static final long serialVersionUID = 10L;
	private String profileCode;
	private List<SecurityFunctionConstant> roles;
	
	public DirectionUserDTO(String userId, String firstName, String lastName, LocalDate dateOfBirth, String placeOfBirth, String cni, ContactDTO contact, AddressDTO address, LocalDateTime createdOn, String createdBy, String updatedBy, LocalDateTime lastModified, String profileCode, Boolean accountLocked) {
		super(userId, firstName, lastName, dateOfBirth, placeOfBirth, cni, contact, address, createdOn, createdBy, updatedBy, lastModified, accountLocked);
		this.profileCode = profileCode;
	}
	
}
