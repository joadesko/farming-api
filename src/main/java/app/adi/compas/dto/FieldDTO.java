package app.adi.compas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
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
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String producerId;
	private boolean verified;
	private Set<PointDTO> area;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@JsonSerialize(using = ToStringSerializer.class)
	private Instant createdAt;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@JsonSerialize(using = ToStringSerializer.class)
	private Instant verifiedAt;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@JsonSerialize(using = ToStringSerializer.class)
	private Instant updatedAt;
}
