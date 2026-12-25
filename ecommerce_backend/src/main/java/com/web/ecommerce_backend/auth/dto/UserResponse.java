package com.web.ecommerce_backend.auth.dto;

import com.web.ecommerce_backend.user.enums.Role;
import com.web.ecommerce_backend.user.enums.UserStatus;

public record UserResponse (
        Long id,
        String firstName,
        String lastName,
        String email,
        Role role,
        UserStatus status
){ }
