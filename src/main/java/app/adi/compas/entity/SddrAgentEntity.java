package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "sddr_agent")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SddrAgentEntity {
	@Id
	private String userId;
	private Integer sddrId;
	private Integer agentTypeId;
}

