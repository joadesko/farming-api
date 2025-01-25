package app.adi.authorization.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ActivateAccountDTO {

	@NotBlank
	private String mainMobilePhone;
	@NotBlank
	private String cni;
	@NotBlank
	private String newPassword;
}

