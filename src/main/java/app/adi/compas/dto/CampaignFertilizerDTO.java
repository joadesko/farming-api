package app.adi.compas.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CampaignFertilizerDTO {
	private Integer campaignId;
	private Integer id;
	private String name;
	private String unit;
	private Integer fertilizerTypeId;
	
}
