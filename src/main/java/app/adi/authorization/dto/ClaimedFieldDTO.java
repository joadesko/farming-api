package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ClaimedFieldDTO implements Serializable {
	@Serial private static final long serialVersionUID = 20L;
	private Integer cropType;
	private float area;
}
