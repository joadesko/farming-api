package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PointDTO implements Serializable {
	@Serial private static final long serialVersionUID = 10L;
	private int rank;
	private double lat;
	private double lon;
	
}
