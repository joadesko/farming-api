package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "company_payment_method")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class CompanyPaymentMethodEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "company_payment_method_id")
	@SequenceGenerator(name = "company_payment_method_id", allocationSize = 1)
	private Integer id;
	private Integer paymentMethodId;
	private Integer companyId;
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "phone_numbers")
	private List<String> phoneNumbers;
}
