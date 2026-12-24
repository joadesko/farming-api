package app.adi.compas.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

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
	@Schema(accessMode = Schema.AccessMode.READ_ONLY)
	private float suggestedQuantity;
}
