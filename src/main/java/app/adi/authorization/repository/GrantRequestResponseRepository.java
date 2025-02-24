package app.adi.authorization.repository;

import app.adi.authorization.entity.GrantRequestResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantRequestResponseRepository extends JpaRepository<GrantRequestResponseEntity, String> {
}
