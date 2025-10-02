package app.adi.compas.service;

import app.adi.compas.constant.CompanySortedColumn;
import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.dto.CompanyDTO;
import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.dto.SupplierCompanyDTO;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.entity.CompanyUserEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CompanyMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.CompanyRepository;
import app.adi.compas.repository.CompanyUserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static app.adi.compas.constant.SecurityFunctionConstant.*;
import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class SupplierCompanyService {
	private final CompanyUserRepository companyUserRepository;
	private final CompanyRepository companyRepository;
	private final UserService userService;
	private final CompanyServicePointService companyServicePointService;
	
	public SupplierCompanyDTO createSupplierCompany(SupplierCompanyDTO supplierCompanyDTO) {
		CompanyEntity companyEntity = CompanyMapper.toCompany(supplierCompanyDTO.getCompany());
		this.companyRepository.save(companyEntity);
		UserEntity  userEntity = this.userService.createUser(supplierCompanyDTO.getCompanyAdmin(), ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN,
				List.of(CREATE_SUPPLIER_ADMIN.name(), CREATE_SUPPLIER.name(), CREATE_COMPANY_SERVICE_POINT.name()));
		CompanyUserEntity companyUserEntity = CompanyUserEntity.builder().companyId(companyEntity.getId()).userId(userEntity.getUserId()).build();
		this.companyUserRepository.save(companyUserEntity);
		CompanyServicePointDTO companyServicePointDTO = CompanyServicePointDTO.builder()
				.companyId(companyEntity.getId())
				.name(companyEntity.getName())
				.address(companyEntity.getAddress())
				.build();
		this.companyServicePointService.createServicePoint(companyServicePointDTO);
		log.info("Supplier company has been created: company [{}]", companyEntity.getId());
		return supplierCompanyDTO;
	}
	
	public SupplierCompanyDTO updateSupplierCompany(Integer companyId, SupplierCompanyDTO supplierCompanyDTO) {
		this.userService.updateUser(supplierCompanyDTO.getCompanyAdmin());
		CompanyEntity companyEntity = this.companyRepository.findById(companyId)
				.orElseThrow(() -> new NotFoundException("Company not found"));
		companyEntity.setName(supplierCompanyDTO.getCompany().getCompanyName());
		companyEntity.setAddress(supplierCompanyDTO.getCompany().getAddress());
		companyEntity.setContact(supplierCompanyDTO.getCompany().getContact());
		this.companyRepository.save(companyEntity);
		log.info("Supplier company has been updated: companyId [{}]", companyEntity.getId());
		return supplierCompanyDTO;
	}
	
	public SupplierCompanyDTO retrieveSupplierCompany(Integer companyId) {
		return this.companyRepository.retrieveSupplierCompany(companyId, ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name());
	}
	
	public PagedResults<SupplierCompanyDTO> retrieveAllSuppliersCompanies(CompanySortedColumn sortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<SupplierCompanyDTO>  suppliers = this.companyRepository.retrieveAllSuppliersCompanies(ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name(),
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortedColumn.getColumn()));
		
		return new PagedResults<>(suppliers.getTotalElements(), suppliers.stream().toList());
	}
	
	public SupplierCompanyDTO retrieveSupplierCompany(String  userId) {
		return this.companyRepository.retrieveCompany(userId, ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name());
	}
	
	public List<CompanyDTO >retrieveAllSupplierCompanies() {
		return this.companyRepository.retrieveAllSupplierCompanies();
	}
	
	
}
