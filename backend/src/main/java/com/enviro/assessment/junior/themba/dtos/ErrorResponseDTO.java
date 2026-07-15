package com.enviro.assessment.junior.themba.dtos;

import lombok.*;

/**
 * Error Response Data Transfer Object
 * Used for standardized error responses in REST API
 * 
 * Fields:
 * - status: HTTP status code
 * - message: Human-readable error message
 * - details: Detailed information about the error
 * - timestamp: When the error occurred (milliseconds since epoch)
 * 
 * AI Usage: DTO structure generated with AI assistance
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponseDTO {
    
    private Integer status;
    private String message;
    private String details;
    private Long timestamp;
}
