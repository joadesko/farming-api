package app.adi.compas.entity;

import app.adi.compas.dto.AddressDTO;
import app.adi.compas.dto.ContactDTO;
import app.adi.compas.dto.SddrDepartmentDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "sddr")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class SddrEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sddr_id")
	@SequenceGenerator(name = "sddr_id", allocationSize = 1)
	private Integer id;
	private String name;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<SddrDepartmentDTO> departments;
	@JdbcTypeCode(SqlTypes.JSON)
	private ContactDTO contact;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
}
