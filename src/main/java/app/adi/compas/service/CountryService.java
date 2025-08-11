package app.adi.compas.service;

import app.adi.compas.dto.CountryDTO;
import app.adi.compas.entity.CountryEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CountryMapper;
import app.adi.compas.repository.CountryRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class CountryService {
	private final CountryRepository countryRepository;
	
	public CountryDTO getCountryData(String countryCode) {
		log.info("Get country data");
		CountryEntity country = this.countryRepository.findCountryByCode(countryCode).orElseThrow(() -> new NotFoundException("Country not found"));
		return CountryMapper.toCountryDTO(country);
	}
	
}
