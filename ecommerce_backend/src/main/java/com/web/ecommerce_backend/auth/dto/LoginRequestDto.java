package com.web.ecommerce_backend.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto (

        @NotBlank(message = "Email is Required")
        @Email(message = "Please enter a valid email")
        String email,

        @NotBlank(message="Password is Required")
        String password
){
}
