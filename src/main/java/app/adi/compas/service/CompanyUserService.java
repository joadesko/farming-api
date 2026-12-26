package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.CompanyUserDTO;
import app.adi.compas.dto.CompanyCriteriaDTO;
import app.adi.compas.entity.CompanyEntity;
import app.adi.compas.entity.CompanyUserEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.exception.FunctionalValidationException;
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
import java.util.Map;
import java.util.Optional;

import static app.adi.compas.constant.SecurityFunctionConstant.*;
import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class CompanyUserService {
	private final CompanyUserRepository companyUserRepository;
	private final CompanyRepository companyRepository;
	private final UserService userService;
	private static final Map<ProfileCodeConstant, List<String>> COMPANY_USER_ROLES = Map.of(ProfileCodeConstant.SUPPLIER_ADMIN, List.of(CREATE_SUPPLIER.name(), CREATE_COMPANY_SERVICE_POINT.name()), ProfileCodeConstant.SUPPLIER, List.of(SUPPLIER.name()));
	
	private ProfileCodeConstant supplierProfile(CompanyUserDTO dto) {
		var profile = ProfileCodeConstant.getProfileCodeConstant(dto.getProfileCode());
		if (!COMPANY_USER_ROLES.containsKey(profile)) {
			throw new FunctionalValidationException("INVALID_PROFILE", "Invalid supplier profile");
		}
		return profile;
	}

	public CompanyUserDTO createSupplier(CompanyUserDTO companyUserDTO) {
		Optional<CompanyEntity> companyEntity = this.companyRepository.findById(companyUserDTO.getCompanyId());
		if (companyEntity.isPresent()) {
			ProfileCodeConstant profileCodeConstant = supplierProfile(companyUserDTO);
			UserEntity userEntity = this.userService.createUser(companyUserDTO, profileCodeConstant, COMPANY_USER_ROLES.get(profileCodeConstant));
			CompanyUserEntity companyUserEntity = CompanyUserEntity.builder().companyId(companyUserDTO.getCompanyId()).userId(userEntity.getUserId()).build();
			this.companyUserRepository.save(companyUserEntity);
			log.info("Supplier has been created: userId [{}]", userEntity.getUserId());
			return companyUserDTO;
		} else {
			throw new NotFoundException("Company not found");
		}

	}
	
	public CompanyUserDTO updateSupplier(String supplierId, CompanyUserDTO companyUserDTO) {
		companyUserDTO.setUserId(supplierId);
		Optional<CompanyUserEntity> companyUserEntity = this.companyUserRepository.findById(supplierId);
		if (companyUserEntity.isPresent()) {
			ProfileCodeConstant profileCodeConstant = supplierProfile(companyUserDTO);
			this.userService.updateUserAndRoles(companyUserDTO, profileCodeConstant, COMPANY_USER_ROLES.get(profileCodeConstant));
			log.info("Supplier has been updated: userId [{}]", supplierId);
			return companyUserDTO;
		}
		throw new NotFoundException("Supplier not found");
	}
	
	public CompanyUserDTO getSupplier(String supplierId) {
		return this.companyUserRepository.getSupplier(supplierId);
	}
	
	public PagedResults<CompanyUserDTO> getSuppliers(CompanyCriteriaDTO criteriaDTO, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<CompanyUserDTO> suppliers = this.companyUserRepository.getAllSuppliers(criteriaDTO.getCompanyId(),
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(suppliers.getTotalElements(), suppliers.stream().toList());
	}
	
}
