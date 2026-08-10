package app.adi.compas.dto.mobile;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MobileFertilizerTypeDTO {
	private Integer fertilizerTypeId;
	private String fertilizerTypeName;
	List<MobileFertilizerDTO> fertilizers;
}
