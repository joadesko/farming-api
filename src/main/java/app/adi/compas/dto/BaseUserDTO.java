package app.adi.compas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class BaseUserDTO {
	private String userId;
	private String firstName;
	private String middleName;
	private String lastName;
	private LocalDate dateOfBirth;
	private String placeOfBirth;
	private String cni;
	private ContactDTO contact;
	private AddressDTO address;
	private LocalDateTime createdOn;
	private String createdBy;
	private String updatedBy;
	private LocalDateTime lastModified;
}
