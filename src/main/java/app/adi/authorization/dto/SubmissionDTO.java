package app.adi.authorization.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionDTO {
	private String grantRequestId;
	private Integer campaignId;
	private String userId;
	private LocalDateTime grantRequestDate;
	private RequestDataDTO requestDataDTO;
	private String grantResponseId;
	private LocalDateTime approvalDate;
	private String processedBy;
	private GrantApprovalDTO approvalData;
	private String reason;
	private String firstName;
	private String middleName;
	private String lastName;
	private LocalDate dateOfBirth;
	private String placeOfBirth;
	private String cni;
	private ContactDTO contact;
	private AddressDTO address;
}
