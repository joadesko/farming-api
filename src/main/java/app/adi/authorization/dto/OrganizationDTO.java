package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationDTO implements Serializable {
	@Serial private static final long serialVersionUID = 4L;
	private Integer organizationId;
	private String organizationName;
	private ContactDTO contact;
	private AddressDTO address;
	private String logoUrl;
	private String webSite;
}