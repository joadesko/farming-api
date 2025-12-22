package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DirectionDTO {
	private Integer id;
	private String acronym;
	private String name;
	private ContactDTO contact;
	private AddressDTO address;
	
}