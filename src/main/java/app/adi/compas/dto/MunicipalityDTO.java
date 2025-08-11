package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MunicipalityDTO {
	private Integer municipalityId;
	private String name;
	private List<DistrictDTO> districts;
	
}
