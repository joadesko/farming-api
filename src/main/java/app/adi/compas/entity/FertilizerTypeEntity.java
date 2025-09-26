package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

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
}
