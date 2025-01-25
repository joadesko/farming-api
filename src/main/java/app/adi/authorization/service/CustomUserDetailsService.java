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
	
	@Override
	public UserDetails loadUserByUsername(String accountName) {
		Optional<AccountEntity> accountEntity = accountRepository.findByAccountName(accountName);
		if (accountEntity.isPresent()) {
			log.info("Retrieved user by accountName: [{}]", accountName);
			AccountEntity account = accountEntity.get();
			UserProfileEntity userProfileEntity = this.userProfileRepository.findByUser(UserEntity.builder().userId(account.getUserId()).build());
			UserProfileDTO userProfileDTO = UserProfileDTO.builder()
					.user(UserMapper.toUserDTO(userProfileEntity.getUser()))
					.profile(ProfileMapper.toProfileDTO(userProfileEntity.getProfile()))
					.build();
			return new AuthorizationUserDTO(account, userProfileDTO);
		}
		throw new NotFoundException(String.format("User with accountName [%s] does not exist", accountName));
		

	}
}
