package app.adi.compas.validation;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.GrantResponseDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.entity.GrantRequestEntity;
import app.adi.compas.entity.GrantResponseEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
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
	
	public void validateGrantRequest(MobileGrantRequestDTO dto) {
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
