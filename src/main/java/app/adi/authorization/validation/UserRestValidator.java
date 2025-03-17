package app.adi.authorization.validation;

import app.adi.authorization.constant.ValidationError;
import app.adi.authorization.dto.UserDTO;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.exception.FunctionalValidationException;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class UserRestValidator {
	private final UserRepository userRepository;
	
	public void validateUserCni(UserDTO userDTO) {
		UserEntity userEntity = this.userRepository.getUserByCni(userDTO.getCni());
		if (userEntity != null) {
			throw new FunctionalValidationException(ValidationError.USER_CIN_UNIQUENESS.getCode(), ValidationError.USER_CIN_UNIQUENESS.getDefaultMessage());
		}
	}
}
