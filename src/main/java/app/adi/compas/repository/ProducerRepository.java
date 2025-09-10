package app.adi.compas.repository;

import app.adi.compas.dto.ProducerPageDTO;
import app.adi.compas.entity.ProducerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProducerRepository extends JpaRepository<ProducerEntity, String> {
	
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
		
