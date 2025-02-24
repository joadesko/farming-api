package app.adi.authorization.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CropDTO {
	private Integer id;
	private String name;
	private Integer type;
}
