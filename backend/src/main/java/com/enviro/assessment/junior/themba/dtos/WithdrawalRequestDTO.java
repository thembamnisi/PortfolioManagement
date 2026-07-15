package com.enviro.assessment.junior.themba.dtos;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Input Data Transfer Object for Withdrawal requests
 * Used for API POST/PUT requests to create/update withdrawals
 * Includes validation annotations for input validation
 * 
 * Fields:
 * - investorId: ID of investor making the withdrawal (required, positive)
 * - investmentId: ID of investment being withdrawn from (required, positive)
 * - withdrawalAmount: Amount to withdraw (required, positive)
 * - withdrawalType: Type of withdrawal - PARTIAL/FULL/RETIREMENT (required)
 * 
 * Validation Rules (enforced by annotations):
 * - All fields are required (@NotNull)
 * - IDs must be positive (@Positive)
 * - Amount must be positive (@Positive)
 * 
 * AI Usage: DTO structure generated with AI assistance
 * Business logic: Validation annotations configured manually
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawalRequestDTO {
    
    @NotNull(message = "Investor ID cannot be null")
    @Positive(message = "Investor ID must be positive")
    private Long investorId;
    
    @NotNull(message = "Investment ID cannot be null")
    @Positive(message = "Investment ID must be positive")
    private Long investmentId;
    
    @NotNull(message = "Withdrawal amount cannot be null")
    @Positive(message = "Withdrawal amount must be positive")
    private BigDecimal withdrawalAmount;
    
    @NotNull(message = "Withdrawal type cannot be null")
    private String withdrawalType;
}
