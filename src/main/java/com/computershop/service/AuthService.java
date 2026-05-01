package com.computershop.service;

import com.computershop.dto.request.LoginRequest;
import com.computershop.dto.response.AuthResponse;
import com.computershop.entity.User;
import com.computershop.enums.Role;
import com.computershop.repository.UserRepository;
import com.computershop.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        return AuthResponse.builder()
                .accessToken(jwt)
                .tokenType("Bearer")
                .expiresIn(86400000L)
                .username(loginRequest.getUsername())
                .role(authentication.getAuthorities().iterator().next().getAuthority())
                .build();
    }

    @Transactional
    public void createDefaultAdmin() {
        log.info("Force creating admin user...");

        User admin = User.builder()
                .username("admin")
                .email("admin@computershop.com")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ROLE_ADMIN)
                .isActive(true)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        userRepository.save(admin);
        log.info("Default admin user created: admin/admin123");
        log.info("Generated password hash: {}", admin.getPassword());
    }
}
