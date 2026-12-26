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

import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

import java.util.Arrays;

import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAnyAuthority;
import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAuthority;
import static org.springframework.security.authorization.AuthorizationManagers.allOf;
import static org.springframework.security.authorization.AuthorizationManagers.anyOf;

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
	
	private static AuthorizationManager<RequestAuthorizationContext> admin(String... permissions) {
		return anyOf(hasAuthority(SUPER_ADMIN), allOf(hasAuthority(ADMIN), hasAnyAuthority(permissions)));
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception  {
		httpSecurity
				.csrf(AbstractHttpConfigurer::disable)
				.cors(httpSecurityCorsConfigurer -> httpSecurityCorsConfigurer.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(authorizeRequests ->
					authorizeRequests.requestMatchers(AUTH_WHITELIST).permitAll()
							.requestMatchers("/producers/me/parcels", "/grant-request").hasAuthority("PRODUCER")
							.requestMatchers("/registration").hasAnyAuthority("AGENT", SUPER_ADMIN)
							.requestMatchers("/parcels/*/verify", "/parcels/pending")
								.access(anyOf(hasAuthority("AGENT"), admin("VERIFY_PARCELS")))
							.requestMatchers(HttpMethod.PUT, "/parcels/*").access(admin("EDIT_PARCELS"))
							.requestMatchers("/dashboard").access(admin("VIEW_STATISTICS"))
							.requestMatchers(HttpMethod.PUT, "/producers/*").access(admin("EDIT_PRODUCERS"))
							.requestMatchers("/producers", "/producers/*").access(admin("VIEW_PRODUCERS"))
							.requestMatchers(HttpMethod.GET, "/campaigns/opened", "/campaigns/receipts").authenticated()
							.requestMatchers(HttpMethod.GET, "/grant-response").hasAuthority("PRODUCER")
							.requestMatchers(HttpMethod.GET, "/campaigns/*/government-allocation")
								.access(admin("CREATE_CAMPAIGN", "APPROVE_FERTILIZER_REQUEST"))
							.requestMatchers("/campaigns/**").access(admin("CREATE_CAMPAIGN"))
							.requestMatchers("/submissions/**", "/grant-response/**").access(admin("APPROVE_FERTILIZER_REQUEST"))
							.requestMatchers("/account/permissions").hasAnyAuthority(ADMIN, SUPER_ADMIN)
							.requestMatchers("/account/new-password").authenticated()
							.requestMatchers("/direction", "/directions/*/agents/**", "/sddrs/*/agents/**").access(admin("CREATE_AGENT"))
							.requestMatchers("/sddrs").access(admin("CREATE_AGENT", "CREATE_SDDR"))
							.requestMatchers("/sddrs/*").access(admin("CREATE_SDDR"))
							.requestMatchers("/suppliers/**").hasAnyAuthority(SUPER_ADMIN, "ROLE_SUPPLIER_COMPANY_ADMIN")
							.requestMatchers("/account/*", "/users/*", "/directions/**", "/sddrs/**",
									"/suppliers-companies-admin/**").hasAuthority(SUPER_ADMIN)
							.requestMatchers("/sddr").hasAnyAuthority(SUPER_ADMIN, "ROLE_SDDR_ADMIN", "ROLE_SDDR_SUPER_ADMIN")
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
