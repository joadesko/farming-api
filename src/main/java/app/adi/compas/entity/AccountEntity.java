package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "account")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class AccountEntity implements Serializable {
	@Serial private static final long serialVersionUID = 100L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_id")
	@SequenceGenerator(name = "account_id", allocationSize = 1)
	private Long accountId;
	private String userId;
	private String username;
	private String password;
	private boolean accountExpired;
	private boolean accountLocked;
	
}
