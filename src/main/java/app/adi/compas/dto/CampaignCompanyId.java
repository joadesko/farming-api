package app.adi.compas.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class CampaignCompanyId implements Serializable {
	private Integer campaignId;
	private Integer companyId;
}
