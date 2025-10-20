package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "internal_user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class InternalUserEntity {
	@Id
	private String internalUserId;
	private Integer directionId;
}

