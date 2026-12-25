package com.web.ecommerce_backend.auth.dto;

public record LoginResponseDto(
        String accessToken,      //"<jwt-token>"
        String tokenType         //"Bearer"
) { }
