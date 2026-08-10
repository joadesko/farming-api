package app.adi.compas.dto;

import app.adi.compas.dto.mobile.MobileFertilizerDTO;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class GrantedFertilizerDTO implements Serializable {
	@Serial private static final long serialVersionUID = 40L;
	private MobileFertilizerDTO fertilizer;
	private float grantedQuantity;
	private float grantedPercent;
}
