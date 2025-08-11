package app.adi.compas.service;


import app.adi.compas.dto.AuthorizationUserDTO;
import app.adi.compas.dto.UserProfileDTO;
import app.adi.compas.entity.AccountEntity;
import app.adi.compas.entity.SecurityFunctionEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.entity.UserProfileEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.ProfileMapper;
import app.adi.compas.mapper.UserMapper;
import app.adi.compas.repository.AccountRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Collectors;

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
					.grantedAuthorities(userProfileEntity.getSecurityFunctions().stream().map(SecurityFunctionEntity::getRole).collect(Collectors.toSet()))
					.build();
			return new AuthorizationUserDTO(account, userProfileDTO);
		}
		throw new NotFoundException(String.format("User with username [%s] does not exist", username));
		

	}
}
