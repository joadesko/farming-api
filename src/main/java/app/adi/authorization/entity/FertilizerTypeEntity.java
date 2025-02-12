package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "fertilizer_type")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FertilizerTypeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fertilizer_id")
	@SequenceGenerator(name = "fertilizer_id", allocationSize = 1)
	private Integer id;
	private String name;
	@OneToMany(mappedBy = "fertilizerType")
	Set<FertilizerEntity> fertilizers;
}
