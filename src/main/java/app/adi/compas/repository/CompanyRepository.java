package app.adi.compas.repository;

import app.adi.compas.dto.SupplierCompanyCriteriaDTO;
import app.adi.compas.dto.SupplierCompanyDTO;
import app.adi.compas.entity.CompanyEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<CompanyEntity, Integer> {
	
	@Query(value =
			"SELECT new app.adi.compas.dto.SupplierCompanyDTO(" +
					"new app.adi.compas.dto.CompanyDTO(cp.id, cp.name, cp.registrationNumber, cp.contact, cp.address), " +
					"new app.adi.compas.dto.UserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified)) " +
					"FROM UserEntity us " +
					"JOIN CompanyUserEntity cuser "+
					"ON us.userId = cuser.userId "+
					"JOIN CompanyEntity cp "+
					"ON cuser.companyId = cp.id "+
					"JOIN UserProfileEntity usp ON us.userId = us.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE p.profileCode = :supplierCompanyAdmin "+
					"AND cp.id = :companyId ")
	SupplierCompanyDTO retrieveSupplierCompany(Integer companyId, String supplierCompanyAdmin);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.SupplierCompanyDTO(" +
					"new app.adi.compas.dto.CompanyDTO(cp.id, cp.name, cp.registrationNumber, cp.contact, cp.address), " +
					"new app.adi.compas.dto.UserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified)) " +
					"FROM UserEntity us " +
					"JOIN CompanyUserEntity cuser "+
					"ON us.userId = cuser.userId "+
					"JOIN CompanyEntity cp "+
					"ON cuser.companyId = cp.id "+
					"JOIN UserProfileEntity usp ON us.userId = us.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE p.profileCode = :supplierCompanyAdmin "+
					"AND cp.id = COALESCE(:#{#supplierCompanyCriteriaDTO.companyId}, cp.id) ")
	Page<SupplierCompanyDTO> retrieveAllSuppliersCompanies(String supplierCompanyAdmin, SupplierCompanyCriteriaDTO supplierCompanyCriteriaDTO, Pageable pageable);
}
