package app.adi.compas.validation;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.CampaignDTO;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;



@Component
@AllArgsConstructor
public class CampaignValidator {
	private final CampaignRepository campaignRepository;
	
	public void validateCampaign(CampaignDTO dto) {
		if (dto.getName() == null || dto.getName().isBlank()) {
			throw new FunctionalValidationException("INVALID_CAMPAIGN", "Nom de campagne obligatoire");
		}
		if (dto.getStartedOn() == null || (dto.getEndedOn() != null && !dto.getEndedOn().isAfter(dto.getStartedOn()))) {
			throw new FunctionalValidationException(ValidationError.CAMPAIGN_DATE_NOT_VALID.getCode(),
					ValidationError.CAMPAIGN_DATE_NOT_VALID.getDefaultMessage());
		}
		if (Boolean.TRUE.equals(dto.getPublished())
				&& campaignRepository.overlaps(dto.getCampaignId(), dto.getStartedOn(), dto.getEndedOn())) {
			throw new FunctionalValidationException(ValidationError.CAMPAIGN_UNIQUENESS.getCode(),
					ValidationError.CAMPAIGN_UNIQUENESS.getDefaultMessage());
		}
	}
}
