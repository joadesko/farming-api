package app.adi.authorization.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class GrantRequestMobileDTO {
	private String id;
	private Integer campaignId;
	private String userId;
	private LocalDateTime date;
	private Set<ClaimedFieldDTO> claimedFields;
	private Set<ClaimedFertilizerDTO> claimedFertilizers;
	private float fieldArea;
}
