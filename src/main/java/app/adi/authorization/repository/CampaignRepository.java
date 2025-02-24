package app.adi.authorization.repository;

import app.adi.authorization.entity.CampaignEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<CampaignEntity, Integer> {
	List<CampaignEntity> findCampaignEntitiesByEndedOnIsNull();
}
