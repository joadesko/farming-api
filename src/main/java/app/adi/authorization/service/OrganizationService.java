package app.adi.authorization.service;

import app.adi.authorization.dto.OrganizationDTO;
import app.adi.authorization.entity.OrganizationEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.OrganizationMapper;
import app.adi.authorization.repository.OrganizationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class OrganizationService {
	private final OrganizationRepository organizationRepository;
	
	public OrganizationDTO createOrganization(OrganizationDTO organizationDTO) {
		OrganizationEntity entity = OrganizationMapper.toOrganization(organizationDTO);
		this.organizationRepository.save(entity);
		log.info("Organization created organization name: [{}]", organizationDTO.getOrganizationName());
		return OrganizationMapper.toOrganizationDTO(entity);
	}
	public OrganizationDTO findOrganizationById(Integer organizationId) {
		OrganizationEntity entity = this.organizationRepository.findById(organizationId).orElseThrow(() ->new NotFoundException("Organization not found"));
		return OrganizationMapper.toOrganizationDTO(entity);
	}
	public List<OrganizationDTO> findAllOrganizations() {
		log.info("Find all organizations");
		return this.organizationRepository.findAll().stream().map(OrganizationMapper::toOrganizationDTO).toList();
	}
	
}
