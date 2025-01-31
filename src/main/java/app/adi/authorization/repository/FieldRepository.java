package app.adi.authorization.repository;

import app.adi.authorization.entity.FieldEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	void deleteByFieldOwner(String fieldOwner);
	List<FieldEntity> findByFieldOwner(String fieldOwner);
}
