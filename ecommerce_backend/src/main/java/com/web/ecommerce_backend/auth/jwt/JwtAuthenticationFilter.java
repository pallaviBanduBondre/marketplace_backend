package com.web.ecommerce_backend.auth.jwt;

import com.web.ecommerce_backend.user.entity.User;
import com.web.ecommerce_backend.user.enums.UserStatus;
import com.web.ecommerce_backend.user.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        // Step 1: Read Authorization header
        String authHeader = request.getHeader("Authorization");

        // Step 2: Skip JWT authentication if no Bearer token exists
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        // Step 3: Extract JWT
        String token = authHeader.substring(7);

        // Step 4: Validate JWT
        if (!jwtService.isTokenValid(token)) {

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid or expired token"
            );

            return;
        }

        // Step 5: Extract user ID
        Long userId;

        try {
            userId = jwtService.extractUserId(token);

        } catch (IllegalArgumentException exception) {

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid user ID in token"
            );

            return;
        }

        // Step 6: Retrieve user from database
        User user = userRepository.findById(userId).orElse(null);

        // Step 7: Check whether user exists
        if (user == null) {

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "User not found"
            );

            return;
        }

        // Step 8: Check account status
        if (user.getStatus() != UserStatus.ACTIVE) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "User account is not active"
            );

            return;
        }

        // Step 9: Create user authority
        String authority = "ROLE_" + user.getRole().name();

        var authorities = List.of(
                new SimpleGrantedAuthority(authority)
        );

        // Step 10: Create Authentication object
        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        user.getId(),
                        null,
                        authorities
                );

        // Step 11: Create SecurityContext
        SecurityContext context =
                SecurityContextHolder.createEmptyContext();

        // Step 12: Store Authentication
        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        // Step 13: Continue request processing
        filterChain.doFilter(request, response);
    }
}