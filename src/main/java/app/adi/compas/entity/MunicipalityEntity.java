package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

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
	@OneToMany(mappedBy = "municipalityId", fetch = FetchType.EAGER)
	private List<DistrictEntity> districts;
}
