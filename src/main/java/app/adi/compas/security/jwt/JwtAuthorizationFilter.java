package app.adi.compas.security.jwt;

import app.adi.compas.properties.JwtSecurityProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class JwtAuthorizationFilter extends OncePerRequestFilter {
	
	private final JwtSecurityProperties jwtSecurityProperties;
    private final JwtUtil  jwtUtil;
    private final UserDetailsService userDetailsService;
    
    public JwtAuthorizationFilter(JwtSecurityProperties jwtSecurityProperties,
		    JwtUtil jwtUtil, UserDetailsService userDetailsService) {
		this.jwtSecurityProperties = jwtSecurityProperties;
		this.jwtUtil = jwtUtil;
		this.userDetailsService = userDetailsService;
		
    }
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String username = null;
		try {
			String jwt = parseJwt(request);
			if (jwt != null && !jwtUtil.isTokenExpired(jwt)) {
				username = jwtUtil.getUsername(jwt);

				UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				if (!userDetails.isAccountNonLocked() || !userDetails.isAccountNonExpired()) {
					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
					return;
				}
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
						userDetails, null, userDetails.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
		} catch (Exception e) {
			log.error("Cannot set user authentication: {}", username, e);
		}

		filterChain.doFilter(request, response);
	}
	
	
	private String parseJwt(HttpServletRequest request) {
		String headerAuth = request.getHeader(jwtSecurityProperties.getJwtTokenHeader());
		if (StringUtils.hasText(headerAuth) && headerAuth.startsWith(jwtSecurityProperties.getJwtTokenPrefix())) {
			return headerAuth.replace(jwtSecurityProperties.getJwtTokenPrefix(), "").trim();
		}
		return null;
	}
}
