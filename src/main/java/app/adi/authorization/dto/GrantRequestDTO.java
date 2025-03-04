package app.adi.authorization.dto;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class GrantRequestDTO  {
	private String id;
	private Integer campaignId;
	private String userId;
	private LocalDateTime date;
	private RequestDataDTO requestData;
}
