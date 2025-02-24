package app.adi.authorization.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class FertilizerDTO {
	private Integer id;
	private String name;
	private Integer type;
	private String unit;
}
