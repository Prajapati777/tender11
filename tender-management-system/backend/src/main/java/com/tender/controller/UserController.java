package com.tender.controller;

import com.tender.dto.UserDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.repository.UserRepository;
import com.tender.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.tender.entity.User;

/**
 * REST Controller for User profile management
 */
@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "User management endpoints")
@SecurityRequirement(name = "bearerAuth")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/profile")
    @Operation(summary = "Get current user profile")
    public ResponseEntity<ApiResponseDTO<UserDTO>> getProfile(Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        UserDTO user = userService.getUserByEmail(email);
        return ResponseEntity.ok(ApiResponseDTO.success(user, "Profile retrieved successfully"));
    }

    @PutMapping("/profile")
    @Operation(summary = "Update user profile")
    public ResponseEntity<ApiResponseDTO<UserDTO>> updateProfile(
            @RequestBody User userDetails,
            Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User user = userRepository.findByEmail(email).orElseThrow();
        UserDTO updated = userService.updateUser(user.getId(), userDetails);
        return ResponseEntity.ok(ApiResponseDTO.success(updated, "Profile updated successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<ApiResponseDTO<UserDTO>> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponseDTO.success(user, "User retrieved successfully"));
    }
}
