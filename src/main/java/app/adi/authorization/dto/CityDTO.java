package app.adi.authorization.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CityDTO {
	private Integer cityId;
	private String name;
}
