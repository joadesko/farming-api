package app.adi.compas.service;

import app.adi.compas.dto.ActivateAccountDTO;
import app.adi.compas.dto.ChangePasswordDTO;
import app.adi.compas.dto.DisableAccountDTO;
import app.adi.compas.dto.MessageResponseDTO;
import app.adi.compas.entity.AccountEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.AccountAlreadyActivatedException;
import app.adi.compas.exception.AccountNotFoundException;
import app.adi.compas.repository.AccountRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class AccountService {
	private final AccountRepository accountRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public MessageResponseDTO activateAccount(ActivateAccountDTO activateAccountDTO) {
		UserEntity user = userRepository.findUserByMainMobilePhoneAndCni(activateAccountDTO.getMainMobilePhone(), activateAccountDTO.getCni()).orElseThrow(() ->new AccountNotFoundException("Account not found"));
		Optional<AccountEntity> existingAccount = accountRepository.findByUserId(user.getUserId());
		if (existingAccount.isPresent()) {
			throw new AccountAlreadyActivatedException("Account already activated");
		}
		AccountEntity account = AccountEntity.builder()
				.username(activateAccountDTO.getMainMobilePhone())
				.userId(user.getUserId())
				.password(this.passwordEncoder.encode(activateAccountDTO.getNewPassword()))
				.build();
		accountRepository.save(account);
		log.info("User account activated");
		return new MessageResponseDTO("Account created successfully!");
	}
	
	public MessageResponseDTO changePassword(ChangePasswordDTO dto) {
		
		AccountEntity account = accountRepository.findByUserId(dto.getUserId()).orElseThrow(() ->new AccountNotFoundException("Account not found"));
		account.setPassword(this.passwordEncoder.encode(dto.getPassword()));
		accountRepository.save(account);
		log.info("Update user -> userId [{}] password", dto.getUserId());
		return new MessageResponseDTO("password updated successfully!");
		
	}
	
	public MessageResponseDTO disableUserAccount(DisableAccountDTO dto) {
		
		AccountEntity account = accountRepository.findByUserId(dto.getUserId()).orElseThrow(() ->new AccountNotFoundException("Account not found"));
		account.setAccountExpired(true);
		accountRepository.save(account);
		log.info("Disable user account -> userId [{}]", dto.getUserId());
		return new MessageResponseDTO("user account disabled successfully!");
		
	}
}
