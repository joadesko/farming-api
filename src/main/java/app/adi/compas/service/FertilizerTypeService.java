package app.adi.compas.service;

import app.adi.compas.dto.FertilizerTypeDTO;
import app.adi.compas.mapper.FertilizerTypeMapper;
import app.adi.compas.repository.FertilizerTypeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class FertilizerTypeService {
	private final FertilizerTypeRepository fertilizerTypeRepository;
	
	public List<FertilizerTypeDTO> getAllFertilizerTypes() {
		log.info("Get all fertilizer types");
		return this.fertilizerTypeRepository.findAll().stream().map(FertilizerTypeMapper::toFertilizerTypeDTO).toList();
	}
	
}
