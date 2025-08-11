package app.adi.compas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "department")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DepartmentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "department_id")
	@SequenceGenerator(name = "department_id", allocationSize = 1)
	private Integer departmentId;
	private String name;
	private Integer regionId;
	@OneToMany(mappedBy = "departmentId", fetch = FetchType.EAGER)
	private List<MunicipalityEntity> municipalities;
}
