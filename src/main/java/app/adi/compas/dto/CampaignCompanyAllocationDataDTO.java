package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignCompanyAllocationDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 60L;
	private FertilizerDTO fertilizer;
	private double grantedQuantity;
	private BigDecimal sellingUnitPrice;
}
