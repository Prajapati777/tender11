package com.tender.controller;

import com.tender.dto.NotificationDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.entity.User;
import com.tender.repository.UserRepository;
import com.tender.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Notification management
 */
@RestController
@RequestMapping("/api/notifications")
@Tag(name = "Notifications", description = "Notification endpoints")
@SecurityRequirement(name = "bearerAuth")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Get user notifications")
    public ResponseEntity<ApiResponseDTO<Page<NotificationDTO>>> getNotifications(
            Authentication authentication,
            Pageable pageable) {
        String email = (String) authentication.getPrincipal();
        User user = userRepository.findByEmail(email).orElseThrow();
        Page<NotificationDTO> notifications = notificationService.getUserNotifications(user, pageable);
        return ResponseEntity.ok(ApiResponseDTO.success(notifications, "Notifications retrieved successfully"));
    }

    @GetMapping("/unread-count")
    @Operation(summary = "Get unread notification count")
    public ResponseEntity<ApiResponseDTO<Long>> getUnreadCount(Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User user = userRepository.findByEmail(email).orElseThrow();
        long count = notificationService.getUnreadNotificationCount(user);
        return ResponseEntity.ok(ApiResponseDTO.success(count, "Unread count retrieved"));
    }

    @PutMapping("/{id}/read")
    @Operation(summary = "Mark notification as read")
    public ResponseEntity<ApiResponseDTO<NotificationDTO>> markAsRead(@PathVariable Long id) {
        NotificationDTO notification = notificationService.markAsRead(id);
        return ResponseEntity.ok(ApiResponseDTO.success(notification, "Notification marked as read"));
    }

    @PutMapping("/mark-all-read")
    @Operation(summary = "Mark all notifications as read")
    public ResponseEntity<ApiResponseDTO<Void>> markAllAsRead(Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User user = userRepository.findByEmail(email).orElseThrow();
        notificationService.markAllAsRead(user);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "All notifications marked as read"));
    }
}
