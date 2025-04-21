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
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GrantRequestValidator {
	private final GrantResponseRepository grantResponseRepository;
	private final GrantRequestRepository grantRequestRepository;
	
	public void validateGrantRequest(GrantRequestMobileDTO dto) {
		Optional<GrantRequestEntity> grantRequestEntity = this.grantRequestRepository.findByCampaignIdAndUserId(dto.getCampaignId(), dto.getUserId());
		if (grantRequestEntity.isPresent()) {
			Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(grantRequestEntity.get().getId());
			if (grantResponseEntity.isPresent()) {
				var responseEntity = grantResponseEntity.get();
				if (responseEntity.getApprovalData() != null) {
					throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_SUBMITTED.getCode(), ValidationError.REQUEST_ALREADY_SUBMITTED.getDefaultMessage());
				}
			} else {
				throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_SUBMITTED.getCode(), ValidationError.REQUEST_ALREADY_SUBMITTED.getDefaultMessage());
			}
		}
	}
	
	public void validateGrantRequestResponse(GrantResponseDTO dto) {
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(dto.getGrantRequestId());
		if (grantResponseEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_STUDY.getCode(), ValidationError.REQUEST_ALREADY_STUDY.getDefaultMessage());
		}
	}
}
