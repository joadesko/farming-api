package app.adi.authorization.service;

import app.adi.authorization.dto.FertilizerTypeDTO;
import app.adi.authorization.entity.FertilizerTypeEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.FertilizerTypeMapper;
import app.adi.authorization.repository.FertilizerTypeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class FertilizerTypeService {
	private final FertilizerTypeRepository fertilizerTypeRepository;
	
	public FertilizerTypeDTO createFertilizerType(FertilizerTypeDTO dto) {
		FertilizerTypeEntity fertilizerType = this.fertilizerTypeRepository.save(FertilizerTypeMapper.toFertilizerTypeEntity(dto));
		log.info("Created fertilizer type: id, name [{}, {}]", fertilizerType.getId(), fertilizerType.getName());
		return FertilizerTypeMapper.toFertilizerTypeDTO(fertilizerType);
	}
	
	public FertilizerTypeDTO updateFertilizerType(Integer id, FertilizerTypeDTO dto) {
		FertilizerTypeEntity entity = this.fertilizerTypeRepository.findById(id)
				.orElseThrow(()->new NotFoundException("Fertilizer type not found"));
		dto.setId(entity.getId());
		this.fertilizerTypeRepository.save(FertilizerTypeMapper.toFertilizerTypeEntity(dto));
		log.info("Fertilizer type updated");
		return dto;
	}
	
	public List<FertilizerTypeDTO> getAllFertilizerTypes() {
		log.info("Get all fertilizer types");
		return this.fertilizerTypeRepository.findAll().stream().map(FertilizerTypeMapper::toFertilizerTypeDTO).toList();
	}
	
}
