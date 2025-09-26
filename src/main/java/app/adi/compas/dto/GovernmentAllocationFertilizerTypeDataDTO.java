package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GovernmentAllocationFertilizerTypeDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 50L;
	private FertilizerTypeDTO fertilizerType;
	private double supplierPrice;
	private double subsidizedPrice;
	private double subsidyRate;
	private double sellingUnitPrice;
}
