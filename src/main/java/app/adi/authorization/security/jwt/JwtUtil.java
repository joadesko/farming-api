package app.adi.authorization.security.jwt;


import app.adi.authorization.dto.AuthorizationUserDTO;
import app.adi.authorization.properties.JwtSecurityProperties;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
@Slf4j
public class JwtUtil {
	
	private final JwtSecurityProperties jwtSecurityProperties;
	
	public JwtUtil(JwtSecurityProperties jwtSecurityProperties) {
		this.jwtSecurityProperties = jwtSecurityProperties;
	}
	
	public String generateJwtToken(AuthorizationUserDTO authUserDetailDTO) {
		return Jwts.builder()
				.subject((authUserDetailDTO.getUsername()))
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtSecurityProperties.getJwtTokenExpiration()))
				.issuer(jwtSecurityProperties.getJwtTokenIssuer())
				.signWith(this.getSignInKey())
				.claim("roles", authUserDetailDTO.getAuthorities())
				.compact();
	}

	public String getAccountName(String token) {
		Claims  claims = this.extractAllClaims(token);
		return claims.getSubject();
	}
	public boolean isTokenExpired(String token) {
		Claims claims = extractAllClaims(token);
		return claims.getExpiration().before(new Date());
	}

	private SecretKey getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(jwtSecurityProperties.getJwtSecret());
		return Keys.hmacShaKeyFor(keyBytes);
	}
	private Claims extractAllClaims(String token) {
		return Jwts
				.parser()
				.verifyWith(getSignInKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
}
