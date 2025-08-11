package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "security_function")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class SecurityFunctionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "security_function_id")
	@SequenceGenerator(name = "security_function_id", allocationSize = 1)
	private Integer id;
	private String role;
}
