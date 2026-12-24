package app.adi.compas.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentMethodDTO implements Serializable {
	@Serial private static final long serialVersionUID = 1L;
	private Integer id;
	private String name;
}
