package app.adi.authorization.repository;

import app.adi.authorization.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ProfileRepository extends JpaRepository<ProfileEntity, Integer> {
	ProfileEntity findByProfileCode(String profileCode);
}
