package app.adi.authorization.entity;

import app.adi.authorization.dto.PointDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "field_owner")
	private UserEntity fieldOwner;
}
