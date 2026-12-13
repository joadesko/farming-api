package app.adi.compas.repository;

import app.adi.compas.dto.DirectionUserCriteriaDTO;
import app.adi.compas.dto.DirectionUserDTO;
import app.adi.compas.entity.DirectionUserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DirectionUserRepository extends JpaRepository<DirectionUserEntity, String> {
	@Query(value =
			"SELECT new app.adi.compas.dto.DirectionUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId " +
					"JOIN DirectionUserEntity du ON us.userId = du.userId " +
					"JOIN UserProfileEntity usp ON du.userId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE du.directionId = :directionId AND us.userId = :userId")
	DirectionUserDTO retrieveDirectionUser(Integer directionId, String userId);

	boolean existsByUserIdAndDirectionId(String userId, Integer directionId);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.DirectionUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN  DirectionUserEntity du ON us.userId = du.userId " +
					"JOIN UserProfileEntity usp ON du.userId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE du.directionId = :#{#criteria.directionId} "+
					"AND p.profileCode = COALESCE(:#{#criteria.profileCode}, p.profileCode) ")
	Page<DirectionUserDTO> retrieveAllDirectionUsers(DirectionUserCriteriaDTO criteria, Pageable pageable);
}
