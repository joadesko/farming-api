package app.adi.compas.repository;

import app.adi.compas.dto.MobileGrantResponseDTO;
import app.adi.compas.entity.GrantResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GrantResponseRepository extends JpaRepository<GrantResponseEntity, String> {
	Optional<GrantResponseEntity> findByGrantRequestId(String grantRequestId);
	
	@Query(value = "SELECT new app.adi.compas.dto.MobileGrantResponseDTO(gr.id, gr.approvalDate, gr.processedBy, gr.approvalData, gr.reason, "
			+ "CASE WHEN gr.approvalData IS NULL THEN null ELSE gr.hash END, grq.id, grq.campaignId, gr.provided) "
			+ "FROM GrantResponseEntity gr "
			+ "JOIN GrantRequestEntity  grq ON gr.grantRequestId = grq.id "
			+ "WHERE grq.userId = :userId")
	List<MobileGrantResponseDTO> retrieveAllUserGrantResponses(String userId);
}