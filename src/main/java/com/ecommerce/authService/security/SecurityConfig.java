package com.ecommerce.authService.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Your Auth Service has endpoints like: /auth/register, /auth/login
 * /auth/refresh
 * 
 * These are public APIs. So you need SecurityConfig to say:
 * .requestMatchers("/auth/**").permitAll()
 * 
 * Otherwise Spring Security will block them.
 * 
 * So SecurityFilterChain is required even in Auth Service.
 * 
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(
				auth -> auth.requestMatchers("/auth/**").permitAll().anyRequest().authenticated());
		return http.build();
	}

}
