package app.adi.compas.service;

import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.entity.CompanyServicePointEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CompanyServicePointMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.CompanyRepository;
import app.adi.compas.repository.CompanyServicePointRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
public class CompanyServicePointService {
	private final CompanyServicePointRepository companyServicePointRepository;
	private final CompanyRepository companyRepository;
	private static final String SORTED_COLUMN = "name";
	
	public CompanyServicePointDTO createServicePoint(CompanyServicePointDTO companyServicePointDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyServicePointDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			CompanyServicePointEntity entity = CompanyServicePointEntity.builder()
					.companyId(companyServicePointDTO.getCompanyId())
					.name(companyServicePointDTO.getName())
					.address(companyServicePointDTO.getAddress())
					.contact(companyServicePointDTO.getContact())
					.build();
			this.companyServicePointRepository.save(entity);
			return companyServicePointDTO;
		} else {
			throw new NotFoundException("Company not found");
		}
	}
	public CompanyServicePointDTO updateServicePoint(Integer servicePointId, CompanyServicePointDTO companyServicePointDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyServicePointDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			CompanyServicePointEntity entity = this.companyServicePointRepository.findById(servicePointId).orElseThrow(() -> new NotFoundException("Company ServicePoint not found"));
			entity.setName(companyServicePointDTO.getName());
			entity.setContact(companyServicePointDTO.getContact());
			entity.setAddress(companyServicePointDTO.getAddress());
			this.companyServicePointRepository.save(entity);
			return companyServicePointDTO;
		} else {
			throw new NotFoundException("Company not found");
		}
	}
	
	public CompanyServicePointDTO retrieveCompanyServicePoint(Integer servicePointId) {
		CompanyServicePointEntity companyServicePointEntity = this.companyServicePointRepository.findById(servicePointId).orElseThrow(() -> new NotFoundException("Company ServicePoint not found"));
		return CompanyServicePointMapper.toDTO(companyServicePointEntity);
	}
	
	public PagedResults<CompanyServicePointDTO> getAllCompanyServicePoints(Integer companyId, Order order, Integer pageIndex, Integer pageSize) {
		Page<CompanyServicePointDTO> servicePoints = this.companyServicePointRepository.retrieveAllCompanyServicePoints(companyId,
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, SORTED_COLUMN));
		return new PagedResults<>(servicePoints.getTotalElements(), servicePoints.stream().toList());
	}
	
	
}
