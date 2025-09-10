package app.adi.compas.repository;

import app.adi.compas.entity.FieldEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	void deleteByProducerId(String producerId);
	
	Set<FieldEntity> getFieldsByProducerId(String producerId);
	
}
