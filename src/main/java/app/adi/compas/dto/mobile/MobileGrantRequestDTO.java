package app.adi.compas.dto.mobile;

import app.adi.compas.dto.ClaimedFertilizerDTO;
import app.adi.compas.dto.ClaimedFieldDTO;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MobileGrantRequestDTO {
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String id;
	private Integer campaignId;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String userId;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private LocalDateTime date;
	private Set<ClaimedFieldDTO> claimedFields;
	private Set<ClaimedFertilizerDTO> claimedFertilizers;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private float fieldArea;
}
