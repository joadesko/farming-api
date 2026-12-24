package app.adi.compas.dto;

import app.adi.compas.entity.AccountEntity;
import app.adi.compas.mapper.AccountMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;

public class AuthorizationUserDTO implements UserDetails {
	private final AccountEntity account;
	private final UserProfileDTO userProfile;
	
	public AuthorizationUserDTO(AccountEntity account, UserProfileDTO userProfile) {
		this.account = account;
		this.userProfile = userProfile;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		var roles = new HashSet<>(this.userProfile.getGrantedAuthorities());
		if (userProfile.getProfile() != null) {
			roles.add("ROLE_" + userProfile.getProfile().getProfileCode());
		}
		return roles.stream().map(SimpleGrantedAuthority::new)
				.sorted(Comparator.comparing(SimpleGrantedAuthority::getAuthority)).toList();
	}
	
	@Override
	public String getPassword() {
		return this.account.getPassword();
	}
	
	@Override
	public String getUsername() {
		return this.account.getUsername();
	}
	
	@Override
	public boolean isAccountNonExpired() {
		return !this.account.isAccountExpired();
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
