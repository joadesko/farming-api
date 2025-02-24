package app.adi.authorization.service;

import app.adi.authorization.dto.CountryDTO;
import app.adi.authorization.entity.CountryEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.CountryMapper;
import app.adi.authorization.repository.CountryRepository;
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
