package app.adi.compas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class CampaignStepDTO {
	private CampaignDTO campaign;
	private CampaignGovernmentAllocationDTO governmentAllocationDTO;
	private CampaignCompanyAllocationDTO companyAllocationDTO;
}
