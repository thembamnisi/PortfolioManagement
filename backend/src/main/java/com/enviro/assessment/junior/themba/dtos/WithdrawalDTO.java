package com.enviro.assessment.junior.themba.dtos;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Output Data Transfer Object for Withdrawal entity
 * Used for API response payloads
 * Contains complete withdrawal information
 * 
 * Fields:
 * - id: Withdrawal unique identifier
 * - investorId: ID of investor making the withdrawal
 * - investmentId: ID of investment being withdrawn from
 * - withdrawalAmount: Amount being withdrawn
 * - withdrawalType: Type of withdrawal (PARTIAL/FULL/RETIREMENT)
 * - status: Current status (PENDING/APPROVED/REJECTED)
 * - createdDate: When the request was created
 * - processedDate: When the request was processed
 * - rejectionReason: Reason for rejection if applicable
 * 
 * AI Usage: DTO structure generated with AI assistance
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawalDTO {
    
    private Long id;
    private Long investorId;
    private Long investmentId;
    private BigDecimal withdrawalAmount;
    private String withdrawalType;
    private String status;
    private LocalDateTime createdDate;
    private LocalDateTime processedDate;
    private String rejectionReason;
}
