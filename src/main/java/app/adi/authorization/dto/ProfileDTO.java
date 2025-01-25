package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileDTO implements Serializable {
	@Serial private static final long serialVersionUID = 10L;
	
	private Integer profileId;
	private String profileCode;
	private String profileName;
	
}
