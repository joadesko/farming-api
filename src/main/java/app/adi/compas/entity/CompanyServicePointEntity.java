package app.adi.compas.entity;

import app.adi.compas.dto.AddressDTO;
import app.adi.compas.dto.ContactDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "company_service_point")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CompanyServicePointEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "company_service_point_id")
	@SequenceGenerator(name = "company_service_point_id", allocationSize = 1)
	private Integer id;
	private Integer companyId;
	private String name;
	@JdbcTypeCode(SqlTypes.JSON)
	private ContactDTO contact;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
}
