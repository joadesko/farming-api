package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fertilizer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FertilizerEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fertilizer_id")
	@SequenceGenerator(name = "fertilizer_id", allocationSize = 1)
	private Integer id;
	private String name;
	private String unit;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "fertilizer_type_id", nullable = false)
	private FertilizerTypeEntity fertilizerType;
}
