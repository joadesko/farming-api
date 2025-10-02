package app.adi.compas.repository;

import app.adi.compas.entity.CampaignGovernmentAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignGovernmentAllocationRepository extends JpaRepository<CampaignGovernmentAllocationEntity, Integer> {}
