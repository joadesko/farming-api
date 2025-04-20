package app.adi.authorization.validation;

import app.adi.authorization.constant.ValidationError;
import app.adi.authorization.dto.GrantResponseDTO;
import app.adi.authorization.entity.GrantResponseEntity;
import app.adi.authorization.exception.FunctionalValidationException;
import app.adi.authorization.repository.GrantResponseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GrantRequestValidator {
	private final GrantResponseRepository grantResponseRepository;
	
	public void validateGrantRequestResponse(GrantResponseDTO dto) {
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(dto.getGrantRequestId());
		if (grantResponseEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_STUDY.getCode(), ValidationError.REQUEST_ALREADY_STUDY.getDefaultMessage());
		}
	}
}
