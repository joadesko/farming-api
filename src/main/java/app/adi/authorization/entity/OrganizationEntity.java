package app.adi.authorization.entity;

import app.adi.authorization.dto.AddressDTO;
import app.adi.authorization.dto.ContactDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "organization")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class OrganizationEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "organization_id")
	@SequenceGenerator(name = "organization_id", allocationSize = 1)
	private Integer organizationId;
	private String organizationName;
	private String logoUrl;
	private String webSite;
	@JdbcTypeCode(SqlTypes.JSON)
	private ContactDTO contact;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
}
