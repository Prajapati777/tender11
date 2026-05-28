package com.tender.dto;

import lombok.*;

/**
 * DTO for notification information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationDTO {
    private Long id;
    private String title;
    private String message;
    private String type;
    private Boolean isRead;
    private Long relatedTenderId;
    private Long relatedBidId;
    private String createdAt;
    private String readAt;
}
