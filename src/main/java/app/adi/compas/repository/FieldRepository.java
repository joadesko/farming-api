package app.adi.compas.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import app.adi.compas.entity.FieldEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	void deleteByProducerId(String producerId);
	
	Set<FieldEntity> getFieldsByProducerId(String producerId);

	@Modifying
	@Query(value = """
    	    INSERT INTO field (id, name, area, verified, producer_id)
        	VALUES (:id, :name, CAST(:area AS jsonb), false, :producerId)
        	ON CONFLICT (id) DO NOTHING
        	""", nativeQuery = true)
	void insertParcel(
    	    @Param("id") String id,
        	@Param("name") String name,
        	@Param("area") String area,
        	@Param("producerId") String producerId
	);
	
}
