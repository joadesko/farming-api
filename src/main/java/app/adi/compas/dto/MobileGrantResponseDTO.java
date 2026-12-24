package app.adi.compas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class MobileGrantResponseDTO {
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String id;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private LocalDateTime date;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String processedBy;
	private GrantApprovalDTO approval;
	private String reason;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String hash;
	private String grantRequestId;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Integer campaignId;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Boolean provided;
}
