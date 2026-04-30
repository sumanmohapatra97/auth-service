package com.ecommerce.authService.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.authService.dto.AuthResponse;
import com.ecommerce.authService.dto.LoginRequest;
import com.ecommerce.authService.dto.RegisterRequest;
import com.ecommerce.authService.entity.User;
import com.ecommerce.authService.repository.UserRepository;
import com.ecommerce.authService.security.JwtUtil;

@Service
public class AuthService {

	private UserRepository userRepository;
	private JwtUtil jwtUtil;
	private PasswordEncoder passwordEncoder;

	public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
		this.jwtUtil = jwtUtil;
		this.passwordEncoder = passwordEncoder;
		this.userRepository = userRepository;
	}

	public void register(RegisterRequest request) {
		User user = new User();
		user.setUsername(request.getUsername());
		user.setRole(request.getRole());
		user.setPassword(passwordEncoder.encode(request.getPassword()));

		userRepository.save(user);
	}

	public AuthResponse login(LoginRequest request) {
		User user = userRepository.findByUserName(request.getUsername()).orElseThrow();

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Password");
		}

		String token = jwtUtil.generateToken(request.getUsername());

		return new AuthResponse(token);

	}

}
