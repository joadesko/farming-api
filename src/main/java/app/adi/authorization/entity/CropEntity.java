package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "crop")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CropEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "crop_id")
	@SequenceGenerator(name = "crop_id", allocationSize = 1)
	private Integer id;
	private String name;
	private Integer type;
}
