package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 50L;
	private Set<GrantedFertilizerDTO> fertilizers;
	private float acceptedArea;
	private float paymentAmount;
	private Set<PaymentMethodDTO>  paymentMethods;
	private OfficeDTO storageLocation;
}
