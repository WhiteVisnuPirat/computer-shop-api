package com.computershop.controller;

import com.computershop.dto.request.LoginRequest;
import com.computershop.dto.response.AuthResponse;
import com.computershop.entity.User;
import com.computershop.repository.UserRepository;
import com.computershop.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints for authentication")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    @Operation(summary = "Authenticate user and return JWT token")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @GetMapping("/test-password")
    @Operation(summary = "Test password matching")
    public String testPassword() {
        User user = userRepository.findByUsername("admin").orElse(null);
        if (user == null) {
            return "Admin not found";
        }
        boolean matches = passwordEncoder.matches("admin123", user.getPassword());
        return "Password matches: " + matches + "\nPassword hash: " + user.getPassword();
    }
}