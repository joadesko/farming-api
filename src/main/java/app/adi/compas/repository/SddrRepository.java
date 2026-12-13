package app.adi.compas.repository;

import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.entity.SddrEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SddrRepository extends JpaRepository<SddrEntity, Integer> {
	@Query("SELECT sdr FROM SddrEntity sdr JOIN SddrUserEntity su ON su.sddrId = sdr.id WHERE su.userId = :userId")
	Optional<SddrEntity> retrieveSddrByUserId(String userId);

	@Query(value =
			"SELECT new app.adi.compas.dto.SddrUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN SddrUserEntity sdu "+
					"ON us.userId = sdu.userId "+
					"JOIN SddrEntity sdr "+
					"ON sdu.sddrId = sdr.id "+
					"JOIN UserProfileEntity usp ON us.userId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE p.profileCode = :sddrAdminUser "+
					"AND sdr.id = :sddrId ")
	SddrUserDTO retrieveSddrAdminUser(Integer sddrId, String sddrAdminUser);

	@Query(value =
			"SELECT new app.adi.compas.dto.SddrUserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, p.profileCode, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId " +
					"JOIN SddrUserEntity sdu ON us.userId = sdu.userId " +
					"JOIN UserProfileEntity usp ON us.userId = usp.userId " +
					"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
					"WHERE sdu.sddrId = :sddrId " +
					"AND us.userId = :userId " +
					"AND p.profileCode = :profileCode")
	SddrUserDTO retrieveSddrUser(Integer sddrId, String userId, String profileCode);
}
