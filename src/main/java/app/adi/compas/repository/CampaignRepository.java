package app.adi.compas.repository;

import app.adi.compas.dto.CampaignReceiptDTO;
import app.adi.compas.entity.CampaignEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<CampaignEntity, Integer> {
	@Query("""
			SELECT c FROM CampaignEntity c
			WHERE c.published = true AND c.startedOn <= :now
			  AND (c.endedOn IS NULL OR c.endedOn > :now)
			ORDER BY c.startedOn DESC
			""")
	List<CampaignEntity> findOpenCampaigns(LocalDateTime now);
	
	Optional<CampaignEntity> findCampaignEntityByEndedOnIsNullOrEndedOnBefore(LocalDateTime endedOn);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.CampaignReceiptDTO(camp.campaignId, camp.name, grant.requestDate) "
					+ "FROM CampaignEntity  camp "
					+ "JOIN GrantRequestEntity grant ON camp.campaignId = grant.campaignId "
					+ "WHERE grant.userId = :userId ")
	List<CampaignReceiptDTO> retrieveCampaignsReceipts(String userId);
}
