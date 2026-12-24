package app.adi.compas.repository;

import app.adi.compas.dto.CampaignFertilizerDTO;
import app.adi.compas.entity.CampaignGovernmentAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignGovernmentAllocationRepository extends JpaRepository<CampaignGovernmentAllocationEntity, Integer> {
	
	default List<Integer> fertilizerTypeIds(Integer campaignId) {
		return findById(campaignId).stream()
				.flatMap(allocation -> allocation.getAllocationData().stream())
				.map(item -> item.getFertilizerType().getId())
				.distinct().toList();
	}

	@Query(value = """

			SELECT
						cga.campaign_id      AS campaignId,
						f.id                 AS fertilizerId,
						f.name               AS name,
						f.unit               AS unit,
						f.fertilizer_type_id AS fertilizerTypeId
				FROM campaign_government_allocation cga
				JOIN LATERAL jsonb_array_elements(cga.allocation_data) elem ON true
				JOIN fertilizer f
						ON (elem->'fertilizerType'->>'id')::int = f.fertilizer_type_id
			""",
			nativeQuery = true
	)
	List<CampaignFertilizerDTO> retrieveCampaignAllocatedFertilizers();
	
	}

