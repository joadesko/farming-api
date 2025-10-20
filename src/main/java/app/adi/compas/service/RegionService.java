package app.adi.compas.service;

import app.adi.compas.dto.RegionDTO;
import app.adi.compas.entity.RegionEntity;
import app.adi.compas.mapper.RegionMapper;
import app.adi.compas.repository.RegionRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class RegionService {
	private final RegionRepository regionRepository;
	
	public List<RegionDTO> getRegions() {
		log.info("Get all regions data");
		List<RegionEntity> regions = this.regionRepository.findAll();
		return regions.stream().map(RegionMapper::toRegionDTO).toList();
	}
	
}
