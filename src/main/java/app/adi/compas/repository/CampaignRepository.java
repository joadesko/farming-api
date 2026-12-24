package app.adi.compas.repository;

import app.adi.compas.dto.CampaignReceiptDTO;
import app.adi.compas.entity.CampaignEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<CampaignEntity, Integer> {
	@Query("""
			SELECT c FROM CampaignEntity c
			WHERE c.published = true AND c.startedOn <= :now
			  AND (c.endedOn IS NULL OR c.endedOn > :now)
			ORDER BY c.startedOn DESC
			""")
	List<CampaignEntity> findOpenCampaigns(LocalDateTime now);
	
	@Query("""
			SELECT COUNT(c) > 0 FROM CampaignEntity c
			WHERE c.published = true AND (:id IS NULL OR c.campaignId <> :id)
			  AND (c.endedOn IS NULL OR c.endedOn > :start)
			  AND (CAST(:endDate AS LocalDateTime) IS NULL OR c.startedOn < :endDate)
			""")
	boolean overlaps(Integer id, LocalDateTime start, LocalDateTime endDate);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.CampaignReceiptDTO(camp.campaignId, camp.name, grant.requestDate) "
					+ "FROM CampaignEntity  camp "
					+ "JOIN GrantRequestEntity grant ON camp.campaignId = grant.campaignId "
					+ "WHERE grant.userId = :userId ")
	List<CampaignReceiptDTO> retrieveCampaignsReceipts(String userId);
}
