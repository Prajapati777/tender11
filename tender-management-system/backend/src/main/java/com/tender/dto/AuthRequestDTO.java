package com.tender.dto;

import lombok.*;

/**
 * DTO for authentication requests/responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequestDTO {
    private String email;
    private String password;
}
