package com.tender.controller;

import com.tender.dto.AuthRequestDTO;
import com.tender.dto.AuthResponseDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.dto.UserDTO;
import com.tender.entity.User;
import com.tender.exception.BadRequestException;
import com.tender.exception.ResourceNotFoundException;
import com.tender.repository.UserRepository;
import com.tender.security.JwtTokenProvider;
import com.tender.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Authentication
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<ApiResponseDTO<AuthResponseDTO>> register(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(User.UserStatus.ACTIVE);
        user.setRole(User.UserRole.BIDDER);
        User savedUser = userRepository.save(user);

        String token = jwtTokenProvider.generateToken(savedUser.getEmail(), savedUser.getRole().toString());
        String refreshToken = jwtTokenProvider.generateRefreshToken(savedUser.getEmail(), savedUser.getRole().toString());

        AuthResponseDTO response = AuthResponseDTO.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(userService.getUserById(savedUser.getId()))
                .message("Registration successful")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(response, "User registered successfully"));
    }

    @PostMapping("/login")
    @Operation(summary = "Login user")
    public ResponseEntity<ApiResponseDTO<AuthResponseDTO>> login(@RequestBody AuthRequestDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }

        if (user.getStatus() == User.UserStatus.BLOCKED) {
            throw new BadRequestException("User account is blocked");
        }

        String token = jwtTokenProvider.generateToken(user.getEmail(), user.getRole().toString());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getEmail(), user.getRole().toString());

        AuthResponseDTO response = AuthResponseDTO.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(userService.getUserById(user.getId()))
                .message("Login successful")
                .build();

        return ResponseEntity.ok(ApiResponseDTO.success(response, "Login successful"));
    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Refresh authentication token")
    public ResponseEntity<ApiResponseDTO<AuthResponseDTO>> refreshToken(@RequestHeader("Authorization") String refreshToken) {
        if (refreshToken == null || !refreshToken.startsWith("Bearer ")) {
            throw new BadRequestException("Invalid token format");
        }

        String token = refreshToken.substring(7);
        if (!jwtTokenProvider.validateToken(token)) {
            throw new BadRequestException("Invalid or expired refresh token");
        }

        String email = jwtTokenProvider.getEmailFromToken(token);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String newToken = jwtTokenProvider.generateToken(user.getEmail(), user.getRole().toString());
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(user.getEmail(), user.getRole().toString());

        AuthResponseDTO response = AuthResponseDTO.builder()
                .token(newToken)
                .refreshToken(newRefreshToken)
                .message("Token refreshed successfully")
                .build();

        return ResponseEntity.ok(ApiResponseDTO.success(response, "Token refreshed"));
    }
}
