package app.adi.compas.repository;

import app.adi.compas.dto.InternalUserCriteriaDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
	
	@Query(value = "SELECT * FROM user_info u where u.contact->>'mainMobilePhone' = :mainMobilePhone and u.cni = :cni", nativeQuery = true)
	Optional<UserEntity> findUserByMainMobilePhoneAndCni(String mainMobilePhone, String cni);
	
	Optional<UserEntity> getUserByCni(String cni);
	
		@Query(value =
				"SELECT new app.adi.compas.dto.UserDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
						"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified) " +
						"FROM UserEntity us " +
						"JOIN UserProfileEntity usp ON us.userId = usp.userId " +
						"JOIN ProfileEntity p ON usp.profile.profileId = p.profileId " +
						"WHERE p.profileCode = COALESCE(:#{#criteriaDTO.profileCode}, p.profileCode) ")
		Page<UserDTO> retrieveAllInternalUsers(InternalUserCriteriaDTO criteriaDTO, Pageable pageable);
	
}
