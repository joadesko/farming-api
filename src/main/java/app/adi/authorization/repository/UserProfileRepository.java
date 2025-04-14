package app.adi.authorization.repository;

import app.adi.authorization.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Long> {
	Optional<UserProfileEntity> findByUserId(String userId);
}
