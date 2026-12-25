package com.web.ecommerce_backend.user.service;

import com.web.ecommerce_backend.auth.dto.UserRegistrationRequest;
import com.web.ecommerce_backend.auth.dto.UserResponse;

public interface UserService {
    UserResponse registerUser(UserRegistrationRequest request);
}
