package app.adi.compas.dto.mobile;

import app.adi.compas.dto.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class MobileCampaignDTO extends BaseCampaignDTO {
	private MobileGrantRequestDTO request;
	private MobileGrantResponseDTO response;
	private CampaignReceiptDTO receipt;
	private List<MobileFertilizerDTO> fertilizers;
}
