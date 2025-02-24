package app.adi.authorization.mapper;

import app.adi.authorization.dto.CityDTO;
import app.adi.authorization.dto.CountryDTO;
import app.adi.authorization.dto.DepartmentDTO;
import app.adi.authorization.dto.RegionDTO;
import app.adi.authorization.entity.CityEntity;
import app.adi.authorization.entity.CountryEntity;
import app.adi.authorization.entity.DepartmentEntity;
import app.adi.authorization.entity.RegionEntity;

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
				.cities(entity.getCities().stream().map(CountryMapper::toCityDTO).toList())
				.build();
	}
	
	private static CityDTO toCityDTO(CityEntity cityEntity) {
		return CityDTO.builder()
				.cityId(cityEntity.getCityId())
				.name(cityEntity.getName())
				.build();
	}
}
