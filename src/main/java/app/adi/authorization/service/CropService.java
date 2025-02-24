package app.adi.authorization.service;

import app.adi.authorization.dto.CropDTO;
import app.adi.authorization.mapper.CropMapper;
import app.adi.authorization.repository.CropRepository;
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
