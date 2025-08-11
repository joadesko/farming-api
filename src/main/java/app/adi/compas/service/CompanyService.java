package app.adi.compas.service;

import app.adi.compas.dto.CompanyDTO;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CompanyMapper;
import app.adi.compas.repository.CompanyRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class CompanyService {
	private final CompanyRepository companyRepository;
	
	public CompanyDTO createCompany(CompanyDTO companyDTO) {
		CompanyEntity entity = CompanyMapper.toCompany(companyDTO);
		this.companyRepository.save(entity);
		log.info("Company created Company name: [{}]", companyDTO.getCompanyName());
		return CompanyMapper.toCompanyDTO(entity);
	}
	public CompanyDTO findCompanyById(Integer CompanyId) {
		CompanyEntity entity = this.companyRepository.findById(CompanyId).orElseThrow(() ->new NotFoundException("Company not found"));
		return CompanyMapper.toCompanyDTO(entity);
	}
	public List<CompanyDTO> findAllCompanies() {
		log.info("Find all Companies");
		return this.companyRepository.findAll().stream().map(CompanyMapper::toCompanyDTO).toList();
	}
	
}
