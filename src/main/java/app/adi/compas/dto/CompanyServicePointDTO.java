package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyServicePointDTO {
	private Integer servicePointId;
	private Integer companyId;
	private String name;
	private ContactDTO contact;
	private AddressDTO address;
}