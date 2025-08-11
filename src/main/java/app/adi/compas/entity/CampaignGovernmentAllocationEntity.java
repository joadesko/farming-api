package app.adi.compas.entity;

import app.adi.compas.dto.CampaignGovernmentAllocationDataDTO;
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
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "campaign_government_allocation_id")
	@SequenceGenerator(name = "campaign_government_allocation_id", allocationSize = 1)
	private Integer campaignGovernmentAllocation_id;
	private Integer campaignId;
	private Integer companyId;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<CampaignGovernmentAllocationDataDTO> allocationData;
}
