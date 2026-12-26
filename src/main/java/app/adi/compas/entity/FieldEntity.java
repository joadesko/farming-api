package app.adi.compas.entity;

import app.adi.compas.dto.PointDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.Set;

@Entity
@Table(name = "field")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FieldEntity {
	@Id
	private String id;
	private String name;
	private boolean verified;
	@JdbcTypeCode(SqlTypes.JSON)
	private Set<PointDTO> area;
	private String producerId;
	@Column(name = "created_at", insertable = false, updatable = false)
	private Instant createdAt;
	private Instant verifiedAt;
	private String verifiedBy;
	private Instant updatedAt;
	private String updatedBy;
}
