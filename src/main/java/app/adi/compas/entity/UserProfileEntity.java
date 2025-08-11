package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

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
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
			name = "user_profile_security_function",
			joinColumns = @JoinColumn(name = "user_profile_id"),
			inverseJoinColumns = @JoinColumn(name = "security_function_id")
	)
	@Builder.Default
	private Set<SecurityFunctionEntity> securityFunctions = new HashSet<>();
	
}
