package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyAllocationFertilizerTypesDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 60L;
	private FertilizerTypeDTO fertilizerType;
	private double grantedQuantity;
	private double sellingUnitPrice;
}
