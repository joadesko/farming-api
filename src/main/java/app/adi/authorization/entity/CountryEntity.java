package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "country")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CountryEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "country_id")
	@SequenceGenerator(name = "country_id", allocationSize = 1)
	private Integer countryId;
	private String code;
	private String name;
	@OneToMany(mappedBy = "countryId", fetch = FetchType.EAGER)
	private List<RegionEntity> regions;
}
