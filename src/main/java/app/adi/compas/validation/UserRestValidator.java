package app.adi.compas.validation;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class UserRestValidator {
	private final UserRepository userRepository;
	
	public void validateUserCni(UserDTO userDTO) {
		if (StringUtils.isBlank(userDTO.getCni())) {
			throw new FunctionalValidationException(ValidationError.USER_CIN_EMPTY.getCode(), ValidationError.USER_CIN_EMPTY.getDefaultMessage());
		}
		Optional<UserEntity> userEntity = this.userRepository.getUserByCni(userDTO.getCni());
		if (userEntity.isPresent()) {
			if (StringUtils.isBlank(userDTO.getUserId())) {
				throw new FunctionalValidationException(ValidationError.USER_CIN_UNIQUENESS.getCode(), ValidationError.USER_CIN_UNIQUENESS.getDefaultMessage());
			}
			if (!userDTO.getUserId().equals(userEntity.get().getUserId())) {
				throw new FunctionalValidationException(ValidationError.USER_CIN_UNIQUENESS.getCode(), ValidationError.USER_CIN_UNIQUENESS.getDefaultMessage());
			}
		}
	}
}
