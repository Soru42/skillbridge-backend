package com.skillbridge.skillbridge_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.skillbridge.skillbridge_backend.repository.UserRepository;
import com.skillbridge.skillbridge_backend.security.JwtAuthFilter;
import com.skillbridge.skillbridge_backend.security.JwtUtil;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	// Password hash karne wala tool (register aur login mein use hoga)
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Main rulebook
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtUtil jwtUtil, UserRepository userRepository)
			throws Exception {

		// Apna JWT guard (filter)
		JwtAuthFilter jwtAuthFilter = new JwtAuthFilter(jwtUtil, userRepository);

		http
				// CSRF band (hum cookie nahi, token use kar rahe hain)
				.csrf(csrf -> csrf.disable())

				// CORS: tumhari CorsConfig ki setting use hogi
				.cors(Customizer.withDefaults())

				// Session nahi rakhni, har request apna token le ke aayegi
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				// Default login page aur popup band
				.formLogin(form -> form.disable()).httpBasic(basic -> basic.disable())

				// Token nahi ya galat ho to 401 do
				.exceptionHandling(ex -> ex.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))

				// Kaun si API open, kaun si locked
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers("/api/health/**", "/api/status/**").permitAll().requestMatchers("/error")
						.permitAll().anyRequest().authenticated())

				// Hamara JWT guard, username/password filter se pehle chale
				.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}