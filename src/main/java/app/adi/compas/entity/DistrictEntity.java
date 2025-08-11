package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "district")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DistrictEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "district_id")
	@SequenceGenerator(name = "district_id", allocationSize = 1)
	private Integer districtId;
	private String name;
	private Integer municipalityId;
}
