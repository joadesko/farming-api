package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "producer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProducerEntity {
	@Id
	private String producerId;
}

