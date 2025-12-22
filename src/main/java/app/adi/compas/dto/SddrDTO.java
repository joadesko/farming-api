package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SddrDTO {
	private Integer id;
	private String name;
	private ContactDTO contact;
	private AddressDTO address;
	private List<SddrDepartmentDTO> departments;
}