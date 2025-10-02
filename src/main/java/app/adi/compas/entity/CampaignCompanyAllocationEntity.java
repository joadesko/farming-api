package app.adi.compas.entity;

import app.adi.compas.dto.CampaignCompanyId;
import app.adi.compas.dto.CompanyAllocationFertilizerTypesDataDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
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
@IdClass(CampaignCompanyId.class)
public class CampaignCompanyAllocationEntity {
	@Id
	private Integer campaignId;
	@Id
	private Integer companyId;
	@JdbcTypeCode(SqlTypes.JSON)
	private List<CompanyAllocationFertilizerTypesDataDTO> allocationData;
}

