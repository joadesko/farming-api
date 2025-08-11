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
public class CampaignGovernmentAllocationDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 50L;
	private FertilizerDTO fertilizer;
	private BigDecimal supplierPrice;
	private BigDecimal subsidizedPrice;
	private double subsidyRate;
	private BigDecimal sellingUnitPrice;
}
