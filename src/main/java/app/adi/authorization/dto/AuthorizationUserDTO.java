package app.adi.authorization.dto;

import app.adi.authorization.entity.AccountEntity;
import app.adi.authorization.mapper.AccountMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class AuthorizationUserDTO implements UserDetails {
	private final AccountEntity account;
	private final UserProfileDTO userProfile;
	
	public AuthorizationUserDTO(AccountEntity account, UserProfileDTO userProfile) {
		this.account = account;
		this.userProfile = userProfile;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(this.userProfile.getProfile().getProfileCode()));
	}
	
	@Override
	public String getPassword() {
		return this.account.getPassword();
	}
	
	@Override
	public String getUsername() {
		return this.account.getAccountName();
	}
	
	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
		return !this.account.isAccountLocked();
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
	
	@Override
	public boolean isEnabled() {
		return true;
	}
	
	public AccountDTO getAccountDTO() {
		return AccountMapper.toAccountDTO(this.account);
	}
	public UserProfileDTO getUserProfileDTO() {
		return this.userProfile;
	}
}
