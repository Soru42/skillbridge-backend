package com.skillbridge.skillbridge_backend.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JwtUtilTest {

    private static final String SECRET = "skillbridge-test-secret-key-at-least-32-characters-long";

    @Test
    void tokenShouldContainEmailAndBeValid() {
        JwtUtil jwtUtil = new JwtUtil(SECRET, 60000);

        String token = jwtUtil.generateToken("sourabh@gmail.com");

        assertTrue(jwtUtil.isTokenValid(token));
        assertEquals("sourabh@gmail.com", jwtUtil.getEmailFromToken(token));
    }

    @Test
    void fakeTokenShouldBeInvalid() {
        JwtUtil jwtUtil = new JwtUtil(SECRET, 60000);

        assertFalse(jwtUtil.isTokenValid("this.is.fake"));
    }

    @Test
    void expiredTokenShouldBeInvalid() {
        // expiry -1000 ms = token pehle hi expire
        JwtUtil jwtUtil = new JwtUtil(SECRET, -1000);

        String token = jwtUtil.generateToken("sourabh@gmail.com");

        assertFalse(jwtUtil.isTokenValid(token));
    }
}