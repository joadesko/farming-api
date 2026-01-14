package app.adi.compas.service;

import app.adi.compas.constant.CompanySortedColumn;
import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.dto.*;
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
	
	public CompanyDTO createSupplierCompany(CompanyDTO company) {
		CompanyEntity companyEntity = CompanyMapper.toCompany(company);
		this.companyRepository.save(companyEntity);
		CompanyServicePointDTO companyServicePointDTO = CompanyServicePointDTO.builder()
				.companyId(companyEntity.getId())
				.name(companyEntity.getName())
				.address(companyEntity.getAddress())
				.build();
		company.setCompanyId(companyEntity.getId());
		this.companyServicePointService.createServicePoint(companyServicePointDTO);
		log.info("Supplier company has been created: company [{}]", companyEntity.getId());
		return company;
	}
	
	public CompanyUserDTO createSupplierCompanyAdmin(CompanyUserDTO companyAdmin) {
		UserEntity  userEntity = this.userService.createUser(companyAdmin, ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN,
				List.of(CREATE_SUPPLIER.name(), CREATE_COMPANY_SERVICE_POINT.name()));
		CompanyUserEntity companyUserEntity = CompanyUserEntity.builder().companyId(companyAdmin.getCompanyId()).userId(userEntity.getUserId()).build();
		companyAdmin.setUserId(userEntity.getUserId());
		this.companyUserRepository.save(companyUserEntity);
		log.info("Supplier company Admin has been created: company [{}]", companyAdmin.getUserId());
		return companyAdmin;
	}
	
	public CompanyDTO updateSupplierCompany(Integer companyId, CompanyDTO company) {
		company.setCompanyId(companyId);
		CompanyEntity companyEntity = this.companyRepository.findById(companyId)
				.orElseThrow(() -> new NotFoundException("Company not found"));
		companyEntity.setName(company.getCompanyName());
		companyEntity.setRegistrationNumber(company.getRegistrationNumber());
		companyEntity.setAddress(company.getAddress());
		companyEntity.setContact(company.getContact());
		this.companyRepository.save(companyEntity);
		log.info("Supplier company has been updated: companyId [{}]", companyEntity.getId());
		return company;
	}
	
	public CompanyUserDTO updateSupplierCompanyAdmin(String adminId, CompanyUserDTO companyAdmin) {
		companyAdmin.setUserId(adminId);
		CompanyEntity companyEntity = this.companyRepository.findById(companyAdmin.getCompanyId())
				.orElseThrow(() -> new NotFoundException("Company not found"));
		this.userService.updateUser(companyAdmin);
		this.companyRepository.save(companyEntity);
		log.info("Supplier company admin  has been updated: companyAdminId [{}]", adminId);
		return companyAdmin;
	}
	
	public SupplierCompanyDTO retrieveSupplierCompany(Integer companyId) {
		return this.companyRepository.retrieveSupplierCompany(companyId, ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name());
	}
	
	public PagedResults<CompanyDTO> retrieveAllSuppliersCompanies(CompanyCriteriaDTO criteria, CompanySortedColumn sortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<CompanyDTO>  suppliers = this.companyRepository.retrieveAllSuppliersCompanies(criteria,
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortedColumn.getColumn()));
		
		return new PagedResults<>(suppliers.getTotalElements(), suppliers.stream().toList());
	}
//	public PagedResults<SupplierCompanyDTO> retrieveAllSuppliersCompanies(CompanySortedColumn sortedColumn, Order order, Integer pageIndex, Integer pageSize) {
//		Page<SupplierCompanyDTO>  suppliers = this.companyRepository.retrieveAllSuppliersCompanies(ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name(),
//				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortedColumn.getColumn()));
//
//		return new PagedResults<>(suppliers.getTotalElements(), suppliers.stream().toList());
//	}
	
	public SupplierCompanyDTO retrieveSupplierCompany(String  userId) {
		return this.companyRepository.retrieveCompany(userId, ProfileCodeConstant.SUPPLIER_COMPANY_ADMIN.name());
	}
	
	public List<CompanyDTO >retrieveAllSupplierCompanies() {
		return this.companyRepository.retrieveAllSupplierCompanies();
	}
	
	
}
