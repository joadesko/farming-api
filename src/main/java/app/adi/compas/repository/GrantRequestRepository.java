package app.adi.compas.repository;

import app.adi.compas.dto.SubmissionDTO;
import app.adi.compas.entity.GrantRequestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrantRequestRepository extends JpaRepository<GrantRequestEntity, String> {
	@Query(value = "SELECT new app.adi.compas.dto.SubmissionDTO(grq, usr, grp) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN UserEntity  usr ON grq.userId = usr.userId "
			+ "LEFT JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "WHERE grq.campaignId = :campaignId "
			+ "ORDER BY usr.firstName, usr.lastName")
	Page<SubmissionDTO> retrieveAllSubmissions(Integer campaignId, Pageable pageable);
	
	@Query(value = "SELECT new app.adi.compas.dto.SubmissionDTO(grq, usr, grp) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "JOIN UserEntity usr ON grq.userId = usr.userId "
			+ "WHERE grq.campaignId = :campaignId "
			+ "AND grp.approvalData IS NOT NULL "
			+ "ORDER BY usr.firstName, usr.lastName")
	Page<SubmissionDTO> retrieveApprovedSubmissions(Integer campaignId, Pageable pageable);
	
	@Query(value = "SELECT new app.adi.compas.dto.SubmissionDTO(grq, usr, grp) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "JOIN UserEntity usr ON grq.userId = usr.userId "
			+ "WHERE grq.campaignId = :campaignId "
			+ "AND grp.approvalData IS NULL "
			+ "ORDER BY usr.firstName, usr.lastName")
	Page<SubmissionDTO> retrieveRejectSubmissions(Integer campaignId, Pageable pageable);
	
	List<GrantRequestEntity> findByUserId(String userId);
	
	@Query(value = "SELECT new app.adi.compas.dto.SubmissionDTO(grq, usr, grp) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN UserEntity  usr ON grq.userId = usr.userId "
			+ "LEFT JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "WHERE grq.id = :submissionId")
	SubmissionDTO retrieveSubmission(String submissionId);
	
	@Query("""
			SELECT COUNT(r) > 0 FROM GrantRequestEntity r
			WHERE r.campaignId = :campaignId AND r.userId = :userId
			  AND (r.validated = true OR r.validated IS NULL)
			""")
	boolean hasActiveRequest(Integer campaignId, String userId);
}


