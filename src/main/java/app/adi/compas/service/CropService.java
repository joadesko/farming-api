package app.adi.compas.service;

import app.adi.compas.dto.CropDTO;
import app.adi.compas.mapper.CropMapper;
import app.adi.compas.repository.CropRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class CropService {
	private final CropRepository cropRepository;
	
	public List<CropDTO> getAllCrops() {
		log.info("Get all crops");
		return this.cropRepository.findAll().stream().map(CropMapper::toCropDTO).toList();
	}
	
}
