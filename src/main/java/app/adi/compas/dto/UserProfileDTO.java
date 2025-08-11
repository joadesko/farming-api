package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileDTO implements Serializable {
	@Serial private static final long serialVersionUID = 6L;
	private UserDTO user;
	private ProfileDTO profile;
	@Builder.Default
	private Set<String> grantedAuthorities = new HashSet<>();
	
}
