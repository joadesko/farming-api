package app.adi.compas.repository;

import app.adi.compas.entity.FieldEntity;
import app.adi.compas.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	void deleteByFieldOwner(UserEntity fieldOwner);
}
