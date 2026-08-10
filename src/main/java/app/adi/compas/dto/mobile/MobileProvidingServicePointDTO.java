package app.adi.compas.dto.mobile;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MobileProvidingServicePointDTO {
	private String providerId;
	private String providerName;
	private String providerTel;
	private Integer serviceId;
	private String serviceTel;
	private double serviceLat;
	private double serviceLon;
}
