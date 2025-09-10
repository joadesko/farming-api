package app.adi.compas.repository;

import app.adi.compas.dto.InternalUserCriteriaDTO;
import app.adi.compas.dto.InternalUserDTO;
import app.adi.compas.entity.InternalUserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface InternalUserRepository extends JpaRepository<InternalUserEntity, String> {
	
	@Query(value =
			"SELECT new app.adi.compas.dto.InternalUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode) " +
					"FROM UserEntity us " +
					"JOIN  InternalUserEntity ins ON us.userId = ins.internalUserId " +
					"JOIN UserProfileEntity usp ON ins.internalUserId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE p.profileCode = COALESCE(:#{#criteria.profileCode}, p.profileCode) ")
	Page<InternalUserDTO> retrieveAllInternalUsers(InternalUserCriteriaDTO criteria, Pageable pageable);
}
