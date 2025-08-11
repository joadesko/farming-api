package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "user_agent")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserAgentEntity {
	@Id
	private String userId;
	private Integer agentTypeId;
}

