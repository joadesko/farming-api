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
	private double lat;
	private double lon;
	private String city;
	private String streetDistrict;
	private String country;
	private String region;
	private int cityCode;
	private int regionCode;
}
