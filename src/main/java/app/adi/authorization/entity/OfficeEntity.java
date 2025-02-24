package app.adi.authorization.entity;

import app.adi.authorization.dto.AddressDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "office")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OfficeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "office_id")
	@SequenceGenerator(name = "office_id", allocationSize = 1)
	private Integer officeId;
	private String officeName;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
}
