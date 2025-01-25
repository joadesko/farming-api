package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileDTO implements Serializable {
	@Serial private static final long serialVersionUID = 6L;
	private UserDTO user;
	private ProfileDTO profile;
	
}
