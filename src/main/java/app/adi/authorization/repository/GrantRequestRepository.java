package app.adi.authorization.repository;

import app.adi.authorization.dto.SubmissionDTO;
import app.adi.authorization.entity.GrantRequestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrantRequestRepository extends JpaRepository<GrantRequestEntity, String> {
	@Query(value = "SELECT new app.adi.authorization.dto.SubmissionDTO(grq.id, grq.campaignId, "
			+ "grq.userId, grq.requestDate, grq.requestData, grp.id, grp.approvalDate, grp.processedBy, "
			+ "grp.approvalData, grp.reason, usr.firstName, usr.middleName, usr.lastName, usr.dateOfBirth, "
			+ "usr.placeOfBirth, usr.cni, usr.contact, usr.address) "
			+ "FROM GrantRequestEntity grq "
			+ "LEFT JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "JOIN UserEntity  usr ON grq.userId = usr.userId "
			+ "WHERE grq.campaignId = :campaignId")
	Page<SubmissionDTO> retrieveAllSubmissions(Integer campaignId, Pageable pageable);
	
	@Query(value = "SELECT new app.adi.authorization.dto.SubmissionDTO(grq.id, grq.campaignId, "
			+ "grq.userId, grq.requestDate, grq.requestData, grp.id, grp.approvalDate, grp.processedBy, "
			+ "grp.approvalData, grp.reason, usr.firstName, usr.middleName, usr.lastName, usr.dateOfBirth, "
			+ "usr.placeOfBirth, usr.cni, usr.contact, usr.address) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "JOIN UserEntity usr ON grq.userId = usr.userId "
			+ "WHERE grq.campaignId = :campaignId "
			+ "AND grp.approvalData IS NOT NULL")
	Page<SubmissionDTO> retrieveApprovedSubmissions(Integer campaignId, Pageable pageable);
	
	@Query(value = "SELECT new app.adi.authorization.dto.SubmissionDTO(grq.id, grq.campaignId, "
			+ "grq.userId, grq.requestDate, grq.requestData, grp.id, grp.approvalDate, grp.processedBy, "
			+ "grp.approvalData, grp.reason, usr.firstName, usr.middleName, usr.lastName, usr.dateOfBirth, "
			+ "usr.placeOfBirth, usr.cni, usr.contact, usr.address) "
			+ "FROM GrantRequestEntity grq "
			+ "JOIN GrantResponseEntity grp ON grq.id = grp.grantRequestId "
			+ "JOIN UserEntity usr ON grq.userId = usr.userId "
			+ "WHERE grq.campaignId = :campaignId "
			+ "AND grp.approvalData IS NULL OR grp.reason IS NULL")
	Page<SubmissionDTO> retrieveRejectSubmissions(Integer campaignId, Pageable pageable);
	
	List<GrantRequestEntity> findByUserId(String userId);
}


