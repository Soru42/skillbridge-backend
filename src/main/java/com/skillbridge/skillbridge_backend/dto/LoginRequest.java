package com.skillbridge.skillbridge_backend.dto;

import jakarta.validation.constraints.NotBlank;

// Login ke time React se aane wala data
public record LoginRequest(

        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Password is required")
        String password

) {
}