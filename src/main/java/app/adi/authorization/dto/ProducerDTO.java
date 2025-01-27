package app.adi.authorization.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProducerDTO extends UserDTO implements Serializable {
	@Serial private static final long serialVersionUID = 50L;
	private List<FieldDTO> fields;
	

}
