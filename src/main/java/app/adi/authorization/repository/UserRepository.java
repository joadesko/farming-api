package app.adi.authorization.repository;

import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
	@Query(value =
	"SELECT new app.adi.authorization.dto.UserDTO(us.userId, us.firstName, us.middleName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
			"us.contact, us.address, us.created, us.createdBy, us.lastModified, us.organizationId ) FROM UserEntity us " +
			"JOIN UserProfileEntity usp ON us.userId = usp.user.userId " +
			"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
			"WHERE p.profileCode = :profileCode")
	List<UserDTO> getAllUserByProfileCode(String profileCode);
	
	@Query(value = "SELECT * FROM user_info u where u.contact->>'mainMobilePhone' = :mainMobilePhone and u.cni = :cni", nativeQuery = true)
	Optional<UserEntity> findUserByMainMobilePhoneAndCni(String mainMobilePhone, String cni);
}
