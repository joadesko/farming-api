package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountDTO implements Serializable {
	@Serial private static final long serialVersionUID = 2L;
	private Long accountId;
	private String username;
	private String userId;
	private boolean accountExpired;
	private boolean accountLocked;
	
}
