package com.repopilot.backend.controller;

import com.repopilot.backend.dto.RegisterRequest;
import com.repopilot.backend.dto.RegisterResponse;
import com.repopilot.backend.model.User;
import com.repopilot.backend.service.AuthService;

import jakarta.validation.Valid;
import com.repopilot.backend.dto.AuthResponse;
import com.repopilot.backend.dto.LoginRequest;
import com.repopilot.backend.dto.UserResponse;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @GetMapping("/me")
public ResponseEntity<UserResponse> getCurrentUser(Principal principal) {
    UserResponse response = authService.getCurrentUser(principal.getName());
    return ResponseEntity.ok(response);
}
@PostMapping("/login")
public ResponseEntity<AuthResponse> login(
        @Valid @RequestBody LoginRequest request) {

    AuthResponse response = authService.login(request);

    return ResponseEntity.ok(response);
}
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = authService.registerUser(request);

        RegisterResponse response = new RegisterResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(response);
    }
}