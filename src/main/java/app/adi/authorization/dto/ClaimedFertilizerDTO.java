package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ClaimedFertilizerDTO implements Serializable {
	@Serial private static final long serialVersionUID = 30L;
	private Integer fertilizerType;
	private float requestedQuantity;
	private float suggestedQuantity;
}
