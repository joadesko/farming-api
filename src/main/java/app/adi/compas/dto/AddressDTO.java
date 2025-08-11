package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO implements Serializable {
	@Serial private static final long serialVersionUID = 1L;
	private int regionCode;
	private String region;
	private int departmentCode;
	private String department;
	private int municipalityCode;
	private String municipality;
	private int districtCode;
	private String district;
	private String otherAddress;
	private double lat;
	private double lon;
}
