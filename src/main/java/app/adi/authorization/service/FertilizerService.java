package app.adi.authorization.service;

import app.adi.authorization.dto.FertilizerDTO;
import app.adi.authorization.entity.FertilizerEntity;
import app.adi.authorization.exception.NotFoundException;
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
	
	public FertilizerDTO createFertilizer(FertilizerDTO dto) {
		FertilizerEntity fertilizer = this.fertilizerRepository.save(FertilizerMapper.toFertilizerEntity(dto));
		log.info("Created fertilizer : id, name [{}, {}]", fertilizer.getId(), fertilizer.getName());
		return FertilizerMapper.toFertilizerDTO(fertilizer);
	}
	
	public FertilizerDTO updateFertilizer(Integer id, FertilizerDTO dto) {
		FertilizerEntity entity = this.fertilizerRepository.findById(id)
				.orElseThrow(()->new NotFoundException("Fertilizer not found"));
		dto.setId(entity.getId());
		this.fertilizerRepository.save(FertilizerMapper.toFertilizerEntity(dto));
		log.info("Fertilizer updated");
		return dto;
	}
	
	public List<FertilizerDTO> getAllFertilizers() {
		log.info("Get all fertilizer");
		return this.fertilizerRepository.findAll().stream().map(FertilizerMapper::toFertilizerDTO).toList();
	}
	
}
