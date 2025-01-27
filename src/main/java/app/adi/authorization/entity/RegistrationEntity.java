package app.adi.authorization.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "registration")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RegistrationEntity {
	
	@Id
	private String id;
	private String registeredUser;
	private String agentId;
	private int type;
	private boolean unfinished;
	private LocalDateTime started;
	private LocalDateTime ended;
	
}
