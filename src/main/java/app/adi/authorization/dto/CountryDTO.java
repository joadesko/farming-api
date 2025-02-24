package app.adi.authorization.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CountryDTO {
	private Integer countryId;
	private String code;
	private String name;
	private List<RegionDTO> regions;
}
