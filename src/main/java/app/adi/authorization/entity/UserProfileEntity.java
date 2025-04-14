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
	private String userId;
	@ManyToOne
	@JoinColumn(name = "profile_id", nullable = false)
	private ProfileEntity profile;
}
