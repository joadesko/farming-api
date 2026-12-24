package app.adi.compas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String createdBy;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String updatedBy;
	private Boolean published;
	
}
