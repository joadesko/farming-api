package app.adi.compas.repository;

import app.adi.compas.entity.CampaignCompanyAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CampaignCompanyAllocationRepository extends JpaRepository<CampaignCompanyAllocationEntity, Integer> {
	Optional<CampaignCompanyAllocationEntity> findCampaignCompanyAllocationByCampaignIdAndCompanyId(Integer campaignId, Integer companyId);

}
