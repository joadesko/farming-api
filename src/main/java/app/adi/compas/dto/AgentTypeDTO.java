package app.adi.compas.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AgentTypeDTO {
	private Integer id;
	private String name;
	private Integer directionId;
}
