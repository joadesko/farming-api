package app.adi.authorization.repository;

import app.adi.authorization.entity.CampaignEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<CampaignEntity, Integer> {
	List<CampaignEntity> findCampaignEntitiesByEndedOnIsNull();
	
	Optional<CampaignEntity> findCampaignEntityByEndedOnIsNullOrEndedOnBefore(LocalDateTime endedOn);
	
}
