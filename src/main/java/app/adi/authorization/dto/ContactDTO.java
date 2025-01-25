package app.adi.authorization.dto;


import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContactDTO implements Serializable {
	@Serial private static final long serialVersionUID = 3L;
	private String phone;
	private String email;
	private String webSite;
	private String mainMobilePhone;
	private String secondMobilePhone;
}
