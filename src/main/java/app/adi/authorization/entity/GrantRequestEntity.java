package app.adi.authorization.entity;

import app.adi.authorization.dto.RequestDataDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "grant_request")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class GrantRequestEntity {
	@Id
	private String id;
	private Integer campaignId;
	private String userId;
	private LocalDateTime requestDate;
	@JdbcTypeCode(SqlTypes.JSON)
	private RequestDataDTO requestData;
	private boolean validated;
}
