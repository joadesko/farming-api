package app.adi.authorization.validation;

import app.adi.authorization.constant.ValidationError;
import app.adi.authorization.dto.GrantRequestMobileDTO;
import app.adi.authorization.dto.GrantResponseDTO;
import app.adi.authorization.entity.GrantRequestEntity;
import app.adi.authorization.entity.GrantResponseEntity;
import app.adi.authorization.exception.FunctionalValidationException;
import app.adi.authorization.repository.GrantRequestRepository;
import app.adi.authorization.repository.GrantResponseRepository;
import lombok.AllArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class GrantRequestValidator {
	private final GrantResponseRepository grantResponseRepository;
	private final GrantRequestRepository grantRequestRepository;
	
	public void validateGrantRequest(GrantRequestMobileDTO dto) {
		List<GrantRequestEntity> grantRequestEntities = this.grantRequestRepository.findByCampaignIdAndUserIdAndValidatedIsTrueOrValidatedIsNull(dto.getCampaignId(), dto.getUserId());
		if (CollectionUtils.isNotEmpty(grantRequestEntities)) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_SUBMITTED.getCode(), ValidationError.REQUEST_ALREADY_SUBMITTED.getDefaultMessage());
		}
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(dto.getId());
		if (grantResponseEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_SUBMITTED.getCode(), ValidationError.REQUEST_ALREADY_SUBMITTED.getDefaultMessage());
		}
		
	}
	
	public void validateGrantRequestResponse(GrantResponseDTO dto) {
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(dto.getGrantRequestId());
		if (grantResponseEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_STUDY.getCode(), ValidationError.REQUEST_ALREADY_STUDY.getDefaultMessage());
		}
	}
}
