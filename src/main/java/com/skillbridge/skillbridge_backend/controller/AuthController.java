package com.skillbridge.skillbridge_backend.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication; // NEW
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping; // NEW
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillbridge.skillbridge_backend.dto.AuthResponse;
import com.skillbridge.skillbridge_backend.dto.LoginRequest;
import com.skillbridge.skillbridge_backend.dto.RegisterRequest;
import com.skillbridge.skillbridge_backend.model.User;
import com.skillbridge.skillbridge_backend.repository.UserRepository;
import com.skillbridge.skillbridge_backend.security.JwtUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;

	public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}

	// POST /api/auth/register
	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {

		// Email ko chhota (lowercase) karo taaki "A@x.com" aur "a@x.com" same ho
		String email = request.email().trim().toLowerCase();

		// Email pehle se registered hai?
		if (userRepository.existsByEmail(email)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Email is already registered"));
		}

		// Password hash karke user save karo
		String hashedPassword = passwordEncoder.encode(request.password());
		User user = new User(request.name().trim(), email, hashedPassword);
		userRepository.save(user);

		// Token banao aur wapas bhejo
		String token = jwtUtil.generateToken(email);
		AuthResponse response = new AuthResponse(token, user.getName(), user.getEmail());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// POST /api/auth/login
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

		String email = request.email().trim().toLowerCase();

		// User dhoondo; mila hi nahi to bhi wahi common message
		User user = userRepository.findByEmail(email).orElse(null);

		if (user == null || !passwordEncoder.matches(request.password(), user.getPassword())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid email or password"));
		}

		String token = jwtUtil.generateToken(user.getEmail());
		AuthResponse response = new AuthResponse(token, user.getName(), user.getEmail());

		return ResponseEntity.ok(response);
	}

	// NEW: GET /api/auth/me (sirf test ke liye, token se current user ki email)
	@GetMapping("/me")
	public ResponseEntity<?> me(Authentication authentication) {

		// Token nahi diya ya galat hai to authentication null hota hai
		if (authentication == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Token is missing or invalid"));
		}

		return ResponseEntity.ok(Map.of("email", authentication.getName()));
	}
}