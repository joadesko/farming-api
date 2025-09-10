package app.adi.compas.repository;

import app.adi.compas.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
	
	@Query(value = "SELECT * FROM user_info u where u.contact->>'mainMobilePhone' = :mainMobilePhone and u.cni = :cni", nativeQuery = true)
	Optional<UserEntity> findUserByMainMobilePhoneAndCni(String mainMobilePhone, String cni);
	
	Optional<UserEntity> getUserByCni(String cni);
	
}
