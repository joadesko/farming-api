package app.adi.compas.repository;

import app.adi.compas.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Long> {
	Optional<UserProfileEntity> findByUserId(String userId);
}
