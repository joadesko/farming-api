package app.adi.compas.mapper;

import app.adi.compas.dto.*;
import app.adi.compas.entity.*;

public class CountryMapper {
	public static CountryDTO toCountryDTO(CountryEntity entity) {
		return CountryDTO.builder()
				.countryId(entity.getCountryId())
				.code(entity.getCode())
				.name(entity.getName())
				.regions(entity.getRegions().stream().map(CountryMapper::toRegionDTO).toList())
				.build();
	}
	
	private static RegionDTO toRegionDTO(RegionEntity regionEntity) {
		return RegionDTO.builder()
				.regionId(regionEntity.getRegionId())
				.name(regionEntity.getName())
				.departments(regionEntity.getDepartments().stream().map(CountryMapper::toDepartmentDTO).toList())
				.build();
	}
	
	private static DepartmentDTO toDepartmentDTO(DepartmentEntity entity) {
		return DepartmentDTO.builder()
				.departmentId(entity.getDepartmentId())
				.name(entity.getName())
				.municipalities(entity.getMunicipalities().stream().map(CountryMapper::toMunicipalityDTO).toList())
				.build();
	}
	
	private static MunicipalityDTO toMunicipalityDTO(MunicipalityEntity entity) {
		return MunicipalityDTO.builder()
				.municipalityId(entity.getMunicipalityId())
				.name(entity.getName())
				.districts(entity.getDistricts().stream().map(CountryMapper::toDistrictDTO).toList())
				.build();
	}
	private static DistrictDTO toDistrictDTO(DistrictEntity entity) {
		return DistrictDTO.builder()
				.districtId(entity.getDistrictId())
				.name(entity.getName())
				.build();
	}
}
