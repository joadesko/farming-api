package app.adi.authorization.repository;

import app.adi.authorization.entity.GrantResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GrantResponseRepository extends JpaRepository<GrantResponseEntity, String> {
	Optional<GrantResponseEntity> findByGrantRequestId(String grantRequestId);
}
