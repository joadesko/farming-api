package app.adi.compas.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class FertilizerDTO {
	private Integer id;
	private String name;
	private String unit;
	private Integer fertilizerTypeId;
}
