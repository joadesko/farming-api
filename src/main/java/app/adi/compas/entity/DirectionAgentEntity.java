package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "direction_agent")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DirectionAgentEntity {
	@Id
	private String userId;
	private Integer directionId;
	private Integer agentTypeId;
}

