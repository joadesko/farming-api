package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "direction_user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DirectionUserEntity {
	@Id
	private String userId;
	private Integer directionId;
}

