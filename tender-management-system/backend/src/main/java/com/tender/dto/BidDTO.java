package com.tender.dto;

import lombok.*;
import java.math.BigDecimal;

/**
 * DTO for bid information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BidDTO {
    private Long id;
    private Long tenderId;
    private Long bidderId;
    private BigDecimal bidAmount;
    private String proposal;
    private String attachmentUrl;
    private String status;
    private Boolean isShortlisted;
    private String feedback;
    private String createdAt;
    private String updatedAt;
    private UserDTO bidder;
    private TenderDTO tender;
}
