package app.adi.authorization.dto;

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
	private Integer fertilizerType;
	private float grantedQuantity;
	private float grantedPercent;
}
