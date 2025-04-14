package app.adi.authorization.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignReceiptDTO {
	private Integer campaignId;
	private String campaignName;
	private LocalDateTime submissionDate;
}
