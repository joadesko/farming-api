package app.adi.authorization.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class GrantRequestResponseDTO {
	private String id;
	private LocalDate approvalDate;
	private String approvedBy;
	private ApprovalDataDTO approvalData;
	private GrantRequestDTO grantRequest;
}
