package app.adi.compas.entity;

import app.adi.compas.dto.GovernmentAllocationFertilizerTypeDataDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "campaign_government_allocation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class CampaignGovernmentAllocationEntity {
	@Id
	private Integer campaignId;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<GovernmentAllocationFertilizerTypeDataDTO> allocationData;
}
