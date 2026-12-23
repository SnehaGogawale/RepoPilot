package com.repopilot.backend.service;

import com.repopilot.backend.dto.AuthResponse;
import com.repopilot.backend.dto.LoginRequest;
import com.repopilot.backend.dto.RegisterRequest;
import com.repopilot.backend.dto.UserResponse;
import com.repopilot.backend.exception.InvalidCredentialsException;
import com.repopilot.backend.model.User;
import com.repopilot.backend.repository.UserRepository;
import com.repopilot.backend.exception.EmailAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
public UserResponse getCurrentUser(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new IllegalStateException(
            "Authenticated user does not exist"
        ));

    return new UserResponse(
        user.getId(),
        user.getName(),
        user.getEmail(),
        user.getCreatedAt()
    );
}
    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public User registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
throw new EmailAlreadyExistsException(request.email());        }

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

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword())) {

            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}