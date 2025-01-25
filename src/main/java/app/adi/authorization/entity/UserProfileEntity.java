package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_profile")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class UserProfileEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_profile_id")
	@SequenceGenerator(name = "user_profile_id", allocationSize = 1)
	private Long userProfileId;
	@OneToOne
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity user;
	@ManyToOne
	@JoinColumn(name = "profile_id", nullable = false)
	private ProfileEntity profile;
}
