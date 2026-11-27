package com.skillbridge.skillbridge_backend.security;

import java.io.IOException;
import java.util.ArrayList;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.web.filter.OncePerRequestFilter;

import com.skillbridge.skillbridge_backend.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Har request pe ek baar chalta hai aur JWT token check karta hai

public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public JwtAuthFilter(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. Authorization header padho
        String header = request.getHeader("Authorization");

        // 2. Header "Bearer " se shuru hona chahiye
        if (header != null && header.startsWith("Bearer ")) {

            // "Bearer " ke 7 characters hata ke sirf token lo
            String token = header.substring(7);

            // 3. Token valid hai?
            if (jwtUtil.isTokenValid(token)) {
                String email = jwtUtil.getEmailFromToken(token);

                // 4. User database mein abhi bhi hai aur abhi tak login nahi mana gaya?
                if (userRepository.existsByEmail(email)
                        && SecurityContextHolder.getContext().getAuthentication() == null) {

                    // Spring Security ko batao: ye user logged in hai
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(email, null, new ArrayList<>());

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        // 5. Request ko aage jaane do (agla filter ya controller)
        filterChain.doFilter(request, response);
    }
}