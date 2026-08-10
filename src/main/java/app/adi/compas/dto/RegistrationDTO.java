package app.adi.compas.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationDTO {
	private String id;
	private int type;
	private ProducerDTO data;
	private String agentId;
	private boolean unfinished;
	private LocalDateTime started;
	private LocalDateTime ended;
	private Integer sddrId;
	
}
