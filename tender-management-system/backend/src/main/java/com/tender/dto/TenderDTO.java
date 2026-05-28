package com.tender.dto;

import lombok.*;
import java.math.BigDecimal;

/**
 * DTO for creating/updating tenders
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenderDTO {
    private Long id;
    private String title;
    private String description;
    private Long categoryId;
    private BigDecimal budget;
    private String deadline;
    private String location;
    private String status;
    private String documentUrl;
    private Integer viewsCount;
    private Boolean isFeatured;
    private String createdAt;
    private String updatedAt;
    private UserDTO createdBy;
    private Integer bidCount;
}
