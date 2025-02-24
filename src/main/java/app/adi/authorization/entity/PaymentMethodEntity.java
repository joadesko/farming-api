package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payment_method")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PaymentMethodEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_method_id")
	@SequenceGenerator(name = "payment_method_id", allocationSize = 1)
	private Integer paymentMethodId;
	private String paymentMethodName;
	private String paymentMethodReference;
}
