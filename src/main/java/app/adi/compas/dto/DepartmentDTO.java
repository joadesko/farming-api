package app.adi.compas.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
	private Integer departmentId;
	private String name;
	private List<MunicipalityDTO> municipalities;
}
