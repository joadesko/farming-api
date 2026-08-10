package app.adi.compas.dto.mobile;

import app.adi.compas.dto.ClaimedFertilizerDTO;
import app.adi.compas.dto.ClaimedFieldDTO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MobileGrantRequestDTO {
	private String id;
	private Integer campaignId;
	private String userId;
	private LocalDateTime date;
	private Set<ClaimedFieldDTO> claimedFields;
	private Set<ClaimedFertilizerDTO> claimedFertilizers;
	private float fieldArea;
}
