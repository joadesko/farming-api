package app.adi.compas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class MobileCampaignDTO extends BaseCampaignDTO {
	private GrantRequestMobileDTO request;
	private GrantResponseMobileDTO response;
	private CampaignReceiptDTO receipt;
	private CampaignAllocatedFertilizersDTO allocatedFertilizers;
}
