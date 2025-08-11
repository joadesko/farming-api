package app.adi.compas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "user_producer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserProducerEntity {
	@Id
	private String userId;
	@OneToMany(mappedBy = "fieldOwner")
	private Set<FieldEntity> fields;
}

