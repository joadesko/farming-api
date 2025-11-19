package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MunicipalityDTO {
	private Integer municipalityId;
	private String name;
}
