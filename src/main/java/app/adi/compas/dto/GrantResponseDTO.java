package app.adi.compas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String producerId;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String producerCin;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String producerFullName;
	
}
