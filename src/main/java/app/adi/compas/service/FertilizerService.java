package app.adi.compas.service;

import app.adi.compas.dto.FertilizerDTO;
import app.adi.compas.mapper.FertilizerMapper;
import app.adi.compas.repository.FertilizerRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class FertilizerService {
	private final FertilizerRepository fertilizerRepository;
	
	public List<FertilizerDTO> getAllFertilizers() {
		log.info("Get all fertilizer");
		return this.fertilizerRepository.findAllWithFertilizerType().stream().map(FertilizerMapper::toFertilizerDTO).toList();
	}
	
}
