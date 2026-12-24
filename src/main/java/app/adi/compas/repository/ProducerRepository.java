package app.adi.compas.repository;

import app.adi.compas.dto.ProducerPageDTO;
import app.adi.compas.entity.ProducerEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProducerRepository extends JpaRepository<ProducerEntity, String> {
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT p FROM ProducerEntity p WHERE p.producerId = :userId")
	Optional<ProducerEntity> lockProducer(String userId);

	@Query(value =
			"SELECT new app.adi.compas.dto.ProducerPageDTO(us.userId, us.firstName, us.lastName, us.contact, " +
					"(SELECT COUNT(f.id) FROM FieldEntity f WHERE f.producerId = prd.producerId) as numberOfFields, " +
					"(SELECT COUNT(f.id) FROM FieldEntity f WHERE f.producerId = prd.producerId AND f.verified = TRUE) as numberOfVerifiedFields) " +
					"FROM UserEntity us " +
					"JOIN ProducerEntity prd ON us.userId = prd.producerId ",
			countQuery = "SELECT COUNT(prd) FROM ProducerEntity prd JOIN UserEntity us ON prd.producerId = us.userId"
	)
	Page<ProducerPageDTO> getAllProducers(Pageable pageable);
	
	
}
		
