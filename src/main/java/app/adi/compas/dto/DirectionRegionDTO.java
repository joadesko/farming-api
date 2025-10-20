package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DirectionRegionDTO {
	private Integer regionId;
	private String name;
}
