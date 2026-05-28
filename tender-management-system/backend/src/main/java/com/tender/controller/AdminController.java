package com.tender.controller;

import com.tender.dto.UserDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.entity.User;
import com.tender.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Admin operations
 */
@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "Admin management endpoints")
@SecurityRequirement(name = "bearerAuth")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    @Operation(summary = "Get all users")
    public ResponseEntity<ApiResponseDTO<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponseDTO.success(users, "Users retrieved successfully"));
    }

    @GetMapping("/users/bidders")
    @Operation(summary = "Get all bidders")
    public ResponseEntity<ApiResponseDTO<List<UserDTO>>> getBidders() {
        List<UserDTO> bidders = userService.getUsersByRole(User.UserRole.BIDDER);
        return ResponseEntity.ok(ApiResponseDTO.success(bidders, "Bidders retrieved successfully"));
    }

    @GetMapping("/users/clients")
    @Operation(summary = "Get all clients")
    public ResponseEntity<ApiResponseDTO<List<UserDTO>>> getClients() {
        List<UserDTO> clients = userService.getUsersByRole(User.UserRole.CLIENT);
        return ResponseEntity.ok(ApiResponseDTO.success(clients, "Clients retrieved successfully"));
    }

    @PutMapping("/users/{id}/block")
    @Operation(summary = "Block a user")
    public ResponseEntity<ApiResponseDTO<Void>> blockUser(@PathVariable Long id) {
        userService.blockUser(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "User blocked successfully"));
    }

    @PutMapping("/users/{id}/unblock")
    @Operation(summary = "Unblock a user")
    public ResponseEntity<ApiResponseDTO<Void>> unblockUser(@PathVariable Long id) {
        userService.unblockUser(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "User unblocked successfully"));
    }
}
