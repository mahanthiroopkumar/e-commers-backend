package com.example.backend.Security;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
@EnableWebSecurity
public class SecurityPhase {
   
	@Bean
	public UserDetailsManager userDetailsManager(DataSource dataSource) {
		return new JdbcUserDetailsManager(dataSource);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http.cors(withDefaults())
		.csrf((csrf) -> csrf.disable())
		.authorizeHttpRequests(auth ->auth.requestMatchers( "/saveSignupDetails","/showMyLoginPage","/findAllProducts/{pagenumber}","/product/{productid}/image")
				.permitAll().requestMatchers("/admin/**").hasRole("ADMIN").anyRequest().authenticated())
				.formLogin(form-> form.loginPage("/showMyLoginPage").loginProcessingUrl("/authenticateTheUser")
						.successHandler((request, response, authentication) -> {
							String role = authentication.getAuthorities().iterator().next().getAuthority();
							switch (role) {
								case "ROLE_ADMIN" : response.sendRedirect("/admin/home");
													break;
								case "ROLE_USER" :  response.sendRedirect("/");
													break;
							default:
								response.sendRedirect("/dashboardDetails");
							}
						})
						.failureHandler((request, response, exception) -> {
						    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //  sets 401
						    response.setContentType("application/json");
						    response.getWriter().write("{\"message\": \"Invalid username or password\"}");
						})
						.permitAll())
				.logout(logout -> logout.permitAll())
				.exceptionHandling(configure -> configure.accessDeniedPage("/access_denied"));
		return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration configuration = new CorsConfiguration();
	    configuration.setAllowedOrigins(List.of("http://localhost:3000"));
	    configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    configuration.setAllowedHeaders(List.of("*"));
	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", configuration);
	    return source;
	}

}
