package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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