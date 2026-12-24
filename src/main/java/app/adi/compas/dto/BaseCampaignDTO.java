package app.adi.compas.dto;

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
	private Integer campaignId;
	private String name;
	private String description;
	private LocalDateTime startedOn;
	private LocalDateTime endedOn;
	private List<Integer> fertilizerTypeIds;
}
