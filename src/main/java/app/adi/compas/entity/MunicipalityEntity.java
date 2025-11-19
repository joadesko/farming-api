package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "municipality")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MunicipalityEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "municipality_id")
	@SequenceGenerator(name = "municipality_id", allocationSize = 1)
	private Integer municipalityId;
	private String name;
	private Integer departmentId;
}
