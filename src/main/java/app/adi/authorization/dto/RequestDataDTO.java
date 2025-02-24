package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestDataDTO implements Serializable {
	@Serial private static final long serialVersionUID = 10L;
	private Set<ClaimedFieldDTO> claimedFields;
	private Set<ClaimedFertilizerDTO> claimedFertilizers;
	private float fieldArea;
}
