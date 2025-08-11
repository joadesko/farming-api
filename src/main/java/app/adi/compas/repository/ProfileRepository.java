package app.adi.compas.repository;

import app.adi.compas.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface ProfileRepository extends JpaRepository<ProfileEntity, Integer> {
	Optional<ProfileEntity> findByProfileCode(String profileCode);
}
