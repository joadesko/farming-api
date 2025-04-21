package app.adi.authorization.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class GrantResponseMobileDTO {
	private String id;
	private LocalDateTime date;
	private String processedBy;
	private GrantApprovalDTO approval;
	private String reason;
	private String hash;
	private String grantRequestId;
	private Integer campaignId;
	private Boolean provided;
}
