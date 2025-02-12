package app.adi.authorization.dto;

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
public class CampaignDTO extends BaseCampaignDTO {
	private Integer status;
	private String createdBy;
	private String updatedBy;
}
