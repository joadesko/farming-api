package app.adi.authorization.service;

import app.adi.authorization.dto.ActivateAccountDTO;
import app.adi.authorization.dto.MessageResponseDTO;
import app.adi.authorization.entity.AccountEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.repository.AccountRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class AccountService {
	private final AccountRepository accountRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public MessageResponseDTO activateAccount(ActivateAccountDTO activateAccountDTO) {
		UserEntity user = userRepository.findUserByMainMobilePhoneAndCni(activateAccountDTO.getMainMobilePhone(), activateAccountDTO.getCni()).orElseThrow(() ->new NotFoundException("User not found"));
		AccountEntity account = AccountEntity.builder()
				.accountName(activateAccountDTO.getMainMobilePhone())
				.userId(user.getUserId())
				.password(this.passwordEncoder.encode(activateAccountDTO.getNewPassword()))
				.build();
		accountRepository.save(account);
		log.info("User account activated");
		return new MessageResponseDTO("Account created successfully!");
	}
}
