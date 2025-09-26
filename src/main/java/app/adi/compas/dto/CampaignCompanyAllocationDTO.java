package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignCompanyAllocationDTO {
	private Integer campaignCompanyAllocationId;
	private Integer campaignId;
	private Integer companyId;
	private List<CompanyAllocationFertilizerTypesDataDTO> allocationData;
}
