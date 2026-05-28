package com.tender.dto;

import lombok.*;

/**
 * DTO for API responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponseDTO<T> {
    private boolean success;
    private String message;
    private T data;
    private Integer statusCode;
    private Long timestamp;

    public static <T> ApiResponseDTO<T> success(T data, String message) {
        return ApiResponseDTO.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .statusCode(200)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    public static <T> ApiResponseDTO<T> error(String message, Integer statusCode) {
        return ApiResponseDTO.<T>builder()
                .success(false)
                .message(message)
                .statusCode(statusCode)
                .timestamp(System.currentTimeMillis())
                .build();
    }
}
