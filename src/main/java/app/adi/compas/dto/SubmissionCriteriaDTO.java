package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionCriteriaDTO {
	private Integer campaignId;
	private Integer submissionStatus;
}
