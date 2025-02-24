package app.adi.authorization.service;

import app.adi.authorization.dto.FertilizerDTO;
import app.adi.authorization.mapper.FertilizerMapper;
import app.adi.authorization.repository.FertilizerRepository;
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
		return this.fertilizerRepository.findAll().stream().map(FertilizerMapper::toFertilizerDTO).toList();
	}
	
}
