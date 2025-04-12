package app.adi.authorization.entity;

import app.adi.authorization.dto.AddressDTO;
import app.adi.authorization.dto.ContactDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "user_info")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserEntity {
	@Id
	private String userId;
	private String firstName;
	private String middleName;
	private String lastName;
	private LocalDate dateOfBirth;
	private String placeOfBirth;
	private String cni;
	@JdbcTypeCode(SqlTypes.JSON)
	private ContactDTO contact;
	@JdbcTypeCode(SqlTypes.JSON)
	private AddressDTO address;
	private String createdBy;
	private String updatedBy;
	private LocalDateTime created;
	private LocalDateTime lastModified;
	private Integer organizationId;
	@OneToMany(mappedBy = "fieldOwner")
	private Set<FieldEntity> fields;
}

