package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fertilizer_type")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FertilizerTypeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fertilizer_type_id")
	@SequenceGenerator(name = "fertilizer_type_id", allocationSize = 1)
	private Integer id;
	private String name;
	@OneToMany(mappedBy = "fertilizerType")
	private List<FertilizerEntity> fertilizers = new ArrayList<>();
}
