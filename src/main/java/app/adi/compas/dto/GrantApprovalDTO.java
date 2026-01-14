package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GrantApprovalDTO implements Serializable {
	@Serial private static final long serialVersionUID = 50L;
	private Set<GrantedFertilizerDTO> fertilizers;
	private float acceptedArea;
	private float paymentAmount;
	private Set<PaymentMethodDTO>  paymentMethods;
	private OfficeDTO pickup; // to be removed use company service point
}
