package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FieldDTO implements Serializable {
	@Serial private static final long serialVersionUID = 20L;
	private String uuid;
	private String name;
	private boolean verified;
	private Set<PointDTO> area;
}
