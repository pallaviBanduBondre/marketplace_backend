package com.web.ecommerce_backend.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRegistrationRequest(
        @NotBlank
        String firstName,

        @NotBlank
        @Size(max=50)
        String lastName,

        @NotBlank
        @Email(message = "Please enter a valid email")
        @Size(max = 150)
        String email,

        @NotBlank
        @Size(max = 20)
        String password,

        @Size(max = 20)
        String phoneNumber
) {
}
