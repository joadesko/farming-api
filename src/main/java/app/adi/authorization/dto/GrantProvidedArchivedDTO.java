package app.adi.authorization.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GrantProvidedArchivedDTO {
	private String grantRequestId;
	private String grantResponseId;
	private String providerId;
	private String producerId;
	private String producerFullName;
	private LocalDateTime date;
	private double latitude;
	private double longitude;
}
