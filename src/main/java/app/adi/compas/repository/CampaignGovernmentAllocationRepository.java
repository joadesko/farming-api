package app.adi.compas.repository;

import app.adi.compas.entity.CampaignGovernmentAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CampaignGovernmentAllocationRepository extends JpaRepository<CampaignGovernmentAllocationEntity, Integer> {
	Optional<CampaignGovernmentAllocationEntity> findCampaignGovernmentAllocationByCampaignId(Integer campaignId);

}
