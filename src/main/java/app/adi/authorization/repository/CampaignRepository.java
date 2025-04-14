package app.adi.authorization.repository;

import app.adi.authorization.dto.CampaignReceiptDTO;
import app.adi.authorization.entity.CampaignEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<CampaignEntity, Integer> {
	List<CampaignEntity> findCampaignEntitiesByEndedOnIsNull();
	
	Optional<CampaignEntity> findCampaignEntityByEndedOnIsNullOrEndedOnBefore(LocalDateTime endedOn);
	
	@Query(value =
			"SELECT new app.adi.authorization.dto.CampaignReceiptDTO(camp.campaignId, camp.name, grant.requestDate) "
					+ "FROM CampaignEntity  camp "
					+ "JOIN GrantRequestEntity grant ON camp.campaignId = grant.campaignId "
					+ "WHERE grant.userId = :userId ")
	List<CampaignReceiptDTO> retrieveCampaignsReceipts(String userId);
}
