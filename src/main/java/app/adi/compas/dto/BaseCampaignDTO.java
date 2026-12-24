package app.adi.compas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class BaseCampaignDTO {
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Integer campaignId;
	private String name;
	private String description;
	private LocalDateTime startedOn;
	private LocalDateTime endedOn;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private List<Integer> fertilizerTypeIds;
}
