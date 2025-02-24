package app.adi.authorization.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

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
}
