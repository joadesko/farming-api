package app.adi.compas.service;

import app.adi.compas.dto.CompanyPaymentMethodDTO;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.entity.CompanyPaymentMethodEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CompanyPaymentMethodMapper;
import app.adi.compas.repository.CompanyPaymentMethodRepository;
import app.adi.compas.repository.CompanyRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class CompanyPaymentMethodService {
	private final CompanyPaymentMethodRepository companyPaymentMethodRepository;
	private final CompanyRepository companyRepository;
	
	public CompanyPaymentMethodDTO createCompanyPaymentMethod(CompanyPaymentMethodDTO companyPaymentMethodDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyPaymentMethodDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			if (CollectionUtils.isNotEmpty(companyPaymentMethodDTO.getReferences())) {
				this.companyPaymentMethodRepository.save(CompanyPaymentMethodMapper.toEntity(companyPaymentMethodDTO));
				return companyPaymentMethodDTO;
			} else {
				throw new NotFoundException("References data not found");
			}
		} else {
			throw new NotFoundException("Company not found");
		}
	}
	
	public CompanyPaymentMethodDTO updateCompanyPaymentMethod(Integer companyPaymentMethodId, CompanyPaymentMethodDTO companyPaymentMethodDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyPaymentMethodDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			if (CollectionUtils.isNotEmpty(companyPaymentMethodDTO.getReferences())) {
				CompanyPaymentMethodEntity entity = this.companyPaymentMethodRepository.findById(companyPaymentMethodDTO.getId()).orElseThrow(() -> new NotFoundException("Company paymentMethod not found"));
				entity.setReferences(companyPaymentMethodDTO.getReferences());
				this.companyPaymentMethodRepository.save(entity);
				return companyPaymentMethodDTO;
			} else {
				throw new NotFoundException("References data not found");
			}
			
		} else {
			throw new NotFoundException("Company not found");
		}
	}
	
	public List<CompanyPaymentMethodDTO> retrieveAllCompanyPaymentMethods(Integer companyId) {
		return this.companyPaymentMethodRepository.retrieveAllCompanyPaymentMethods(companyId);
	}
	
	
}
