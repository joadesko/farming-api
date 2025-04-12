package app.adi.authorization.repository;

import app.adi.authorization.entity.FieldEntity;
import app.adi.authorization.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	void deleteByFieldOwner(UserEntity fieldOwner);
}
