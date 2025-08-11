package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "campaign")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class CampaignEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "campaign_id")
	@SequenceGenerator(name = "campaign_id", allocationSize = 1)
	private Integer campaignId;
	private String name;
	private String description;
	private LocalDateTime startedOn;
	private LocalDateTime endedOn;
	private LocalDateTime createdOn;
	private LocalDateTime lastModified;
	private String createdBy;
	private String updatedBy;
	private Boolean published;
}
