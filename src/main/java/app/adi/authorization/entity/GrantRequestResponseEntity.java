package app.adi.authorization.entity;

import app.adi.authorization.dto.ApprovalDataDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "grant_request_response")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class GrantRequestResponseEntity {
	@Id
	private String id;
	private LocalDate approvalDate;
	private String approvedBy;
	@JdbcTypeCode(SqlTypes.JSON)
	private ApprovalDataDTO approvalData;
	@OneToOne
	@JoinColumn(name = "grant_request_id", nullable = false)
	private GrantRequestEntity grantRequest;
	
}
