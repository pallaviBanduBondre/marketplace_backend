package com.web.ecommerce_backend.auth.controller;

import com.web.ecommerce_backend.auth.dto.LoginRequestDto;
import com.web.ecommerce_backend.auth.dto.LoginResponseDto;
import com.web.ecommerce_backend.auth.dto.UserRegistrationRequest;
import com.web.ecommerce_backend.auth.dto.UserResponse;
import com.web.ecommerce_backend.auth.service.AuthService;
import com.web.ecommerce_backend.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRegistrationRequest request){
        UserResponse response = userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<String > getCurrentUser(Authentication authentication){
        return ResponseEntity.ok("Authenticated user ID: " + authentication.getName());
    }

    @GetMapping("/admin-test")
    public ResponseEntity<String> adminTest(){
        return ResponseEntity.ok("Welcome Admin! You have access.");
    }
}
