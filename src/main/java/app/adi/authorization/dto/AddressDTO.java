package app.adi.authorization.dto;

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
	private String countryCode;
	private String country;
	private int regionCode;
	private String region;
	private int departmentCode;
	private String department;
	private int cityCode;
	private String city;
	private String streetDistrict;
	private double lat;
	private double lon;
}
