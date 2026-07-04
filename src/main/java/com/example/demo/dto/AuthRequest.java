package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Format must be a valid email address")
        String email,

        @NotBlank(message = "Password is required")
        String password
) {
}
