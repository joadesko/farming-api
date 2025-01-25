package app.adi.authorization.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class SessionDTO {
	private String type = "Bearer";
	private String accessToken;
	private AccountDTO account;
	private UserProfileDTO userProfile;
	
	public SessionDTO(String accessToken, AuthorizationUserDTO authorizationUserDTO) {
		this.accessToken = accessToken;
		this.account = authorizationUserDTO.getAccountDTO();
		this.userProfile = authorizationUserDTO.getUserProfileDTO();
	}
}
