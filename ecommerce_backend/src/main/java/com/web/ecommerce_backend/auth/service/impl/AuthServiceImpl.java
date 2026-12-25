package com.web.ecommerce_backend.auth.service.impl;


import com.web.ecommerce_backend.auth.dto.LoginRequestDto;
import com.web.ecommerce_backend.auth.dto.LoginResponseDto;
import com.web.ecommerce_backend.auth.jwt.JwtService;
import com.web.ecommerce_backend.auth.service.AuthService;
import com.web.ecommerce_backend.user.entity.User;
import com.web.ecommerce_backend.user.enums.UserStatus;
import com.web.ecommerce_backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public LoginResponseDto login(LoginRequestDto request){

        // Step 1: Find user by email
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid credentials"));

        // Step 2: Verify password
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        // Step 3: Verify account status
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new IllegalStateException("User is not active");
        }

        // Step 4: Generate JWT
        String token = jwtService.generateToken(user);

        // Step 5: Return login response
        return new LoginResponseDto(token, "Bearer");
    }
}

