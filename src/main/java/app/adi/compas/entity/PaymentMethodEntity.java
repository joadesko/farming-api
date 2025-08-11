package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payment_method")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class PaymentMethodEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_method_id")
	@SequenceGenerator(name = "payment_method_id", allocationSize = 1)
	private Integer id;
	private String name;
}
