package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfficeDTO implements Serializable {
	@Serial private static final long serialVersionUID = 100L;
	private Integer id;
	private String name;
	private AddressDTO address;
}
