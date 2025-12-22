package app.adi.compas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class CampaignAllocatedFertilizersDTO {
	private Integer campaignId;
	List<FertilizerDTO> fertilizers;
}
