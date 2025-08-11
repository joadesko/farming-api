package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DistrictDTO {
	private Integer districtId;
	private String name;
}
