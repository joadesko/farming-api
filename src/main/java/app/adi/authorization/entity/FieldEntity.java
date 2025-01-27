package app.adi.authorization.entity;

import app.adi.authorization.dto.PointDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
	private String fieldOwner;
}
