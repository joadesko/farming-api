package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InternalUserDirectionDTO {
	private String userId;
	private Integer directionId;
	private String acronym;
	private String name;
}