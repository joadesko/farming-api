package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "region")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RegionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "region_id")
	@SequenceGenerator(name = "region_id", allocationSize = 1)
	private Integer regionId;
	private String name;
	private Integer countryId;
	@OneToMany(mappedBy = "regionId", fetch = FetchType.EAGER)
	private List<DepartmentEntity> departments;
}
