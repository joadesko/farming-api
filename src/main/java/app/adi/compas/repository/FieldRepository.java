package app.adi.compas.repository;

import app.adi.compas.dto.DashboardDTO;
import app.adi.compas.entity.FieldEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import java.util.Optional;
import java.util.Set;

@Repository
public interface FieldRepository extends JpaRepository<FieldEntity, String> {
	@Query("""
			SELECT new app.adi.compas.dto.DashboardDTO(
				(SELECT COUNT(p) FROM ProducerEntity p), COUNT(f),
				COUNT(CASE WHEN f.verified = true THEN 1 END),
				COUNT(CASE WHEN f.verified = false THEN 1 END))
			FROM FieldEntity f
			""")
	DashboardDTO dashboard();

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT f FROM FieldEntity f WHERE f.id = :id")
	Optional<FieldEntity> lockParcel(String id);

	Page<FieldEntity> findByVerifiedFalse(Pageable pageable);

	@Modifying
	@Query(value = """
			UPDATE field SET verified = true, verified_at = CURRENT_TIMESTAMP, verified_by = :agentId
			WHERE id = :id AND verified = false
			""", nativeQuery = true)
	int verifyParcel(@Param("id") String id, @Param("agentId") String agentId);

	@Modifying
	@Query(value = """
			INSERT INTO field (id, name, area, verified, producer_id, verified_at, verified_by)
			VALUES (:id, :name, CAST(:area AS jsonb), true, :producerId, CURRENT_TIMESTAMP, :agentId)
			ON CONFLICT (id) DO UPDATE
			SET name = EXCLUDED.name, area = EXCLUDED.area,
			    verified = true, verified_at = COALESCE(field.verified_at, EXCLUDED.verified_at),
			    verified_by = COALESCE(field.verified_by, EXCLUDED.verified_by)
			WHERE field.producer_id = EXCLUDED.producer_id
			""", nativeQuery = true)
	int saveRegistrationField(@Param("id") String id, @Param("name") String name,
			@Param("area") String area, @Param("agentId") String agentId,
			@Param("producerId") String producerId);
	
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
