package app.adi.authorization.repository;

import app.adi.authorization.entity.GrantRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantRequestRepository extends JpaRepository<GrantRequestEntity, String> {
}
