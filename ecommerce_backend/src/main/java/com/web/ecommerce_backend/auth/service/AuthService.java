package com.web.ecommerce_backend.auth.service;

import com.web.ecommerce_backend.auth.dto.LoginRequestDto;
import com.web.ecommerce_backend.auth.dto.LoginResponseDto;

public interface AuthService {
     LoginResponseDto login(LoginRequestDto request);
}
