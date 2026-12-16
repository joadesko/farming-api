package app.adi.compas.repository;

import app.adi.compas.dto.SddrUserCriteriaDTO;
import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.entity.SddrUserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SddrUserRepository extends JpaRepository<SddrUserEntity, String> {
	
	@Query(value =
			"SELECT new app.adi.compas.dto.SddrUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN  SddrUserEntity  sdu ON us.userId = sdu.userId " +
					"JOIN UserProfileEntity usp ON sdu.userId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"JOIN SddrEntity s ON s.id = sdu.sddrId " +
					"WHERE sdu.sddrId = :#{#criteria.sddrId} " +
					"AND p.profileCode = COALESCE(:#{#criteria.profileCode}, p.profileCode) ")
	Page<SddrUserDTO> retrieveAllSddrUsers(SddrUserCriteriaDTO criteria, Pageable pageable);
}
