package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "account")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class AccountEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_id")
	@SequenceGenerator(name = "account_id", allocationSize = 1)
	private Long accountId;
	private String userId;
	private String accountName;
	private String password;
	private boolean accountLocked;
	
}
