package app.adi.authorization.entity;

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
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fertilizer_type_id")
	@SequenceGenerator(name = "fertilizer_type_id", allocationSize = 1)
	private Integer id;
	private String name;
	private String description;
	@ManyToOne
	@JoinColumn(name="fertilizer_type_id", nullable=false)
	private FertilizerTypeEntity fertilizerType;
}
