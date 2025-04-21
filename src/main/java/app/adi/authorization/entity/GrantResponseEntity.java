package app.adi.authorization.entity;

import app.adi.authorization.dto.GrantApprovalDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "grant_response")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class GrantResponseEntity {
	@Id
	private String id;
	private LocalDateTime approvalDate;
	private String processedBy;
	@JdbcTypeCode(SqlTypes.JSON)
	private GrantApprovalDTO approvalData;
	private String reason;
	private String hash;
	private String grantRequestId;
	private Boolean provided;
	
	
}
