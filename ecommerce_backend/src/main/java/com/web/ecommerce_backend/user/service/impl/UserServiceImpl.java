package com.web.ecommerce_backend.user.service.impl;

import com.web.ecommerce_backend.auth.dto.UserRegistrationRequest;
import com.web.ecommerce_backend.auth.dto.UserResponse;
import com.web.ecommerce_backend.exception.EmailAlreadyExistsException;
import com.web.ecommerce_backend.user.entity.User;
import com.web.ecommerce_backend.user.enums.Role;
import com.web.ecommerce_backend.user.enums.UserStatus;
import com.web.ecommerce_backend.user.repository.UserRepository;
import com.web.ecommerce_backend.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private  final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse registerUser(UserRegistrationRequest request){
        if(userRepository.existsByEmail(request.email()))
            throw new EmailAlreadyExistsException("Email already exist");

        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(Role.CUSTOMER);
        user.setStatus(UserStatus.ACTIVE);


        User savedUser =  userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getStatus()
        );
    }
}
