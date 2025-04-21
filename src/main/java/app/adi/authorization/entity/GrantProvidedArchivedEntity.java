package app.adi.authorization.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "grant_provided_archived")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class GrantProvidedArchivedEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "grant_provided_archived_id")
	@SequenceGenerator(name = "grant_provided_archived_id", allocationSize = 1)
	private Long id;
	private String grantRequestId;
	private String grantResponseId;
	private String providerId;
	private String producerId;
	private String producerFullName;
	private LocalDateTime providedDate;
	private double latitude;
	private double longitude;
}
