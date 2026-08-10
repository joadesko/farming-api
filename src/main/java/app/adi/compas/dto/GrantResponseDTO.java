package app.adi.compas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class GrantResponseDTO extends MobileGrantResponseDTO {
	private String producerId;
	private String producerCin;
	private String producerFullName;
	
}
