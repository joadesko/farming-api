package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "city")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CityEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "city_id")
	@SequenceGenerator(name = "city_id", allocationSize = 1)
	private Integer cityId;
	private String name;
	private Integer departmentId;
}
