package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDTO implements Serializable {
	@Serial private static final long serialVersionUID = 4L;
	private Integer companyId;
	private String companyName;
	private String registrationNumber;
	private ContactDTO contact;
	private AddressDTO address;
}