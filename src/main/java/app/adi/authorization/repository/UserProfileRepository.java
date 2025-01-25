package app.adi.authorization.repository;

import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Long> {
	UserProfileEntity findByUser(UserEntity user);
}
