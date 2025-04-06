package app.adi.authorization.validation;

import app.adi.authorization.constant.ValidationError;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.exception.FunctionalValidationException;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class UserRestValidator {
	private final UserRepository userRepository;
	
	public void validateUserCni(UserDTO userDTO) {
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
