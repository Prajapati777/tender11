package com.tender.dto;

import lombok.*;

/**
 * DTO for user information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String companyName;
    private String role;
    private String status;
    private String profileImageUrl;
    private String bio;
    private Boolean verified;
    private String createdAt;
    private String updatedAt;
}
