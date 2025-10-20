package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DirectionDTO {
	private Integer directionId;
	private String acronym;
	private String name;
	private ContactDTO contact;
	private AddressDTO address;
	private List<DirectionRegionDTO> regions;
	
}