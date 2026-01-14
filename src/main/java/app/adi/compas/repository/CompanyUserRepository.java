package app.adi.compas.repository;

import app.adi.compas.dto.CompanyUserDTO;
import app.adi.compas.entity.CompanyUserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyUserRepository extends JpaRepository<CompanyUserEntity, String> {
	
	@Query(value =
			"SELECT new app.adi.compas.dto.CompanyUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, usc.companyId, usp.profile.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN CompanyUserEntity usc ON us.userId = usc.userId " +
					"JOIN UserProfileEntity usp ON us.userId = usp.userId " +
					"WHERE usc.userId = :supplierId")
	CompanyUserDTO getSupplier(String supplierId);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.CompanyUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, usc.companyId, usp.profile.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN CompanyUserEntity usc ON us.userId = usc.userId " +
					"JOIN UserProfileEntity usp ON us.userId = usp.userId " +
					"WHERE usp.profile.profileCode != 'SUPPLIER_COMPANY_ADMIN' "+
					"AND usc.companyId = :companyId")
	Page<CompanyUserDTO> getAllSuppliers(Integer companyId, Pageable pageable);
}
