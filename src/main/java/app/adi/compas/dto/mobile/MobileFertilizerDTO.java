package app.adi.compas.dto.mobile;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MobileFertilizerDTO implements Serializable {
	@Serial private static final long serialVersionUID = 1L;
	private Integer id;
	private String name;
	private String unit;
}
