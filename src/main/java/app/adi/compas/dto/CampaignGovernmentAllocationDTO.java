package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignGovernmentAllocationDTO {
	private Integer campaignGovernmentAllocationId;
	private Integer campaignId;
	private List<GovernmentAllocationFertilizerTypeDataDTO> allocationData;
}
