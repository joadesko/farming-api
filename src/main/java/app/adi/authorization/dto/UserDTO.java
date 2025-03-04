package app.adi.authorization.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class UserDTO implements Serializable {
	@Serial private static final long serialVersionUID = 2405172041950251807L;
	
	private String userId;
	private String firstName;
	private String middleName;
	private String lastName;
	private LocalDate dateOfBirth;
	private String placeOfBirth;
	private String cni;
	private ContactDTO contact;
	private AddressDTO address;
	private LocalDateTime created;
	private String createdBy;
	private String updatedBy;
	private LocalDateTime lastModified;
	private Integer organizationId;
}
