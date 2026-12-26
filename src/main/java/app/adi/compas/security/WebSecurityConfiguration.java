package app.adi.compas.security;


import app.adi.compas.security.jwt.JwtAuthenticationEntryPoint;
import app.adi.compas.security.jwt.JwtAuthorizationFilter;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@AllArgsConstructor
public class WebSecurityConfiguration {
	
	private static final String ADMIN = "ROLE_DIRECTION_ADMIN";
	private static final String SUPER_ADMIN = "ROLE_DIRECTION_SUPER_ADMIN";

	private final JwtAuthorizationFilter jwtAuthorizationFilter;
	private final JwtAuthenticationEntryPoint authenticationEntryPoint;
	
	private static final String[] AUTH_WHITELIST = {
			// public endpoint
			"/login",
			"/sign-up",
			"/adi-authorization-service/**",
			"/adi-authorization-service.yaml"
	};
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception  {
		httpSecurity
				.csrf(AbstractHttpConfigurer::disable)
				.cors(httpSecurityCorsConfigurer -> httpSecurityCorsConfigurer.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(authorizeRequests ->
					authorizeRequests.requestMatchers(AUTH_WHITELIST).permitAll()
							.requestMatchers("/producers/me/parcels", "/grant-request").hasAuthority("PRODUCER")
							.requestMatchers(HttpMethod.PUT, "/parcels/*").hasAnyAuthority(ADMIN, SUPER_ADMIN)
							.requestMatchers("/registration", "/parcels/*/verify", "/parcels/pending")
								.hasAnyAuthority("AGENT", ADMIN, SUPER_ADMIN)
							.requestMatchers(HttpMethod.GET, "/campaigns/opened", "/campaigns/receipts").authenticated()
							.requestMatchers(HttpMethod.GET, "/grant-response").hasAuthority("PRODUCER")
							.requestMatchers("/dashboard", "/producers", "/producers/*", "/users/*",
									"/campaigns/**", "/submissions/**", "/grant-response", "/grant-response/**")
								.hasAnyAuthority(ADMIN, SUPER_ADMIN)
							.requestMatchers("/account/new-password").authenticated()
							.requestMatchers("/account/*", "/direction", "/directions/**").hasAnyAuthority(ADMIN, SUPER_ADMIN)
							.requestMatchers("/sddr", "/sddrs/**").hasAnyAuthority(ADMIN, SUPER_ADMIN, "ROLE_SDDR_ADMIN", "ROLE_SDDR_SUPER_ADMIN")
							.anyRequest().authenticated())
				.exceptionHandling(exception -> exception.authenticationEntryPoint(this.authenticationEntryPoint))
				.sessionManagement(sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		httpSecurity.addFilterBefore(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);
		return httpSecurity.build();
	}
	
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration().applyPermitDefaultValues();
		configuration.setAllowedMethods(Arrays.asList("HEAD", "GET", "POST", "PUT", "DELETE", "OPTIONS"));
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}

}
