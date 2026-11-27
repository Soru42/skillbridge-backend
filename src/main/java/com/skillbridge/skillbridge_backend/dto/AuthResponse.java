package com.skillbridge.skillbridge_backend.dto;

// Login/Register ke baad React ko ye wapas milega
public record AuthResponse(
        String token,
        String name,
        String email
) {
}