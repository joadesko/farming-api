package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agent_type")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class AgentTypeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "agent_type_id")
	@SequenceGenerator(name = "agent_type_id", allocationSize = 1)
	private Integer id;
	private String name;
	private Integer directionId;
	
}
