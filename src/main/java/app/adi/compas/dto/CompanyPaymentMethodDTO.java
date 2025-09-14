package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyPaymentMethodDTO {
	private Integer id;
	private Integer companyId;
	private Integer paymentMethodId;
	private String paymentMethod;
	private List<String> phoneNumbers;
}
