package app.adi.authorization.service;


import app.adi.authorization.dto.AuthorizationUserDTO;
import app.adi.authorization.dto.UserProfileDTO;
import app.adi.authorization.entity.AccountEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.entity.UserProfileEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.ProfileMapper;
import app.adi.authorization.mapper.UserMapper;
import app.adi.authorization.repository.AccountRepository;
import app.adi.authorization.repository.UserProfileRepository;
import app.adi.authorization.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service("userDetailsService")
@AllArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {
	
	private final UserProfileRepository userProfileRepository;
	private final AccountRepository accountRepository;
	private final UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) {
		Optional<AccountEntity> accountEntity = accountRepository.findByUsername(username);
		if (accountEntity.isPresent()) {
			log.info("Retrieved user by username: [{}]", username);
			AccountEntity account = accountEntity.get();
			UserProfileEntity userProfileEntity = this.userProfileRepository.findByUserId(account.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));
			UserEntity userEntity = this.userRepository.findById(account.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));
			UserProfileDTO userProfileDTO = UserProfileDTO.builder()
					.user(UserMapper.toUserDTO(userEntity))
					.profile(ProfileMapper.toProfileDTO(userProfileEntity.getProfile()))
					.build();
			return new AuthorizationUserDTO(account, userProfileDTO);
		}
		throw new NotFoundException(String.format("User with username [%s] does not exist", username));
		

	}
}
