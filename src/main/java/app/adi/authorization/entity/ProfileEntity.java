package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profile")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProfileEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "profile_id")
	@SequenceGenerator(name = "profile_id", allocationSize = 1)
	private Integer profileId;
	private String profileCode;
	private String profileName;
}
