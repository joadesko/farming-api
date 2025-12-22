package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "sddr_user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SddrUserEntity {
	@Id
	private String userId;
	private Integer sddrId;
}

