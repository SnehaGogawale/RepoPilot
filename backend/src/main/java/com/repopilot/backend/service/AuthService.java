package com.repopilot.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.repopilot.backend.dto.RegisterRequest;
import com.repopilot.backend.model.User;
import com.repopilot.backend.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
public User registerUser(RegisterRequest request) {

    if (userRepository.existsByEmail(request.email())) {
        throw new IllegalArgumentException(
            "Email is already registered"
        );
    }

    String encodedPassword =
        passwordEncoder.encode(request.password());

    User user = new User(
        null,
        request.name(),
        request.email(),
        encodedPassword,
        null
    );

    return userRepository.save(user);
}
}