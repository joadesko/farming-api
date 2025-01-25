package app.adi.authorization.dto;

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
	private String accountName;
	private String userId;
	private boolean accountLocked;
	
}
