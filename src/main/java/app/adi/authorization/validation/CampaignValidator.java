package app.adi.authorization.validation;

import app.adi.authorization.constant.ValidationError;
import app.adi.authorization.dto.CampaignDTO;
import app.adi.authorization.entity.CampaignEntity;
import app.adi.authorization.exception.FunctionalValidationException;
import app.adi.authorization.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@AllArgsConstructor
public class CampaignValidator {
	private final CampaignRepository campaignRepository;
	
	public void validateCampaign(CampaignDTO dto) {
		if (dto.getEndedOn() != null && dto.getEndedOn().isBefore(dto.getStartedOn())) {
			throw new FunctionalValidationException(ValidationError.CAMPAIGN_DATE_NOT_VALID.getCode(), ValidationError.CAMPAIGN_DATE_NOT_VALID.getDefaultMessage());
		}
		
		Optional<CampaignEntity> campaignEntity = this.campaignRepository.findCampaignEntityByEndedOnIsNullOrEndedOnBefore(LocalDateTime.now());
		if (campaignEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.CAMPAIGN_UNIQUENESS.getCode(), ValidationError.CAMPAIGN_UNIQUENESS.getDefaultMessage());
		}
	}
}
