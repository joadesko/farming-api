package app.adi.compas.entity;

import app.adi.compas.dto.AddressDTO;
import app.adi.compas.dto.ContactDTO;
import app.adi.compas.dto.DirectionRegionDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "direction")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class DirectionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "direction_id")
	@SequenceGenerator(name = "direction_id", allocationSize = 1)
	private Integer id;
	private String acronym;
	private String name;
	@JdbcTypeCode(SqlTypes.JSON)
	private ContactDTO contact;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<DirectionRegionDTO> regions;

}
