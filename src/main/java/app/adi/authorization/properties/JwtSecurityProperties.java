package app.adi.authorization.properties;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "adi.security")
@Getter
@Setter
@NoArgsConstructor
public class JwtSecurityProperties {
	private String jwtSecret;
	private long jwtTokenExpiration;
	private String jwtTokenPrefix;
	private String jwtTokenHeader;
	private String jwtTokenIssuer;
	
}
