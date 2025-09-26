package app.adi.compas.entity;

import app.adi.compas.dto.CompanyAllocationFertilizerTypesDataDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "campaign_company_allocation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class CampaignCompanyAllocationEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "campaign_company_allocation_id")
	@SequenceGenerator(name = "campaign_company_allocation_id", allocationSize = 1)
	private Integer campaignCompanyAllocationId;
	private Integer campaignId;
	private Integer companyId;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<CompanyAllocationFertilizerTypesDataDTO> allocationData;
}
