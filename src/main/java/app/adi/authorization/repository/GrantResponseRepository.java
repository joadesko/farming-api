package app.adi.authorization.repository;

import app.adi.authorization.entity.GrantResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GrantResponseRepository extends JpaRepository<GrantResponseEntity, String> {
	Optional<GrantResponseEntity> findByGrantRequestId(String grantRequestId);
	
	@Query(value = "SELECT  gr  "
			+ "FROM GrantResponseEntity gr "
			+ "JOIN GrantRequestEntity  grq ON gr.grantRequestId = grq.id "
			+ "WHERE grq.userId = :userId")
	List<GrantResponseEntity> retrieveAllUserGrantResponses(String userId);
}
