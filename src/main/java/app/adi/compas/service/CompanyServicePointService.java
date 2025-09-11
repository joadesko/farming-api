package app.adi.compas.service;

import app.adi.compas.constant.CompanyServicePointSortedColumn;
import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.dto.SupplierCompanyCriteriaDTO;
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
	
	public CompanyServicePointDTO createServicePoint(CompanyServicePointDTO companyServicePointDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyServicePointDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			this.companyServicePointRepository.save(CompanyServicePointMapper.toEntity(companyServicePointDTO));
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
	
	public PagedResults<CompanyServicePointDTO> getAllCompanyServicePoints(SupplierCompanyCriteriaDTO criteriaDTO, CompanyServicePointSortedColumn sortColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<CompanyServicePointDTO> servicePoints = this.companyServicePointRepository.retrieveAllCompanyServicePoints(criteriaDTO.getCompanyId(),
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortColumn.getColumn()));
		return new PagedResults<>(servicePoints.getTotalElements(), servicePoints.stream().toList());
	}
	
	
}
