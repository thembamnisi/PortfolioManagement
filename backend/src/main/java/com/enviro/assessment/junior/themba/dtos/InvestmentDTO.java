package com.enviro.assessment.junior.themba.dtos;

import lombok.*;
import java.math.BigDecimal;

/**
 * Data Transfer Object for Investment entity
 * Used for API request/response payloads
 * 
 * Fields:
 * - id: Investment unique identifier
 * - productName: Name of investment product
 * - productDescription: Description of product
 * - investmentType: Type of investment
 * - currentBalance: Current investment balance
 * - interestRate: Annual interest rate
 * - maximumWithdrawalAmount: 90% of current balance (calculated)
 * 
 * AI Usage: DTO structure generated with AI assistance
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InvestmentDTO {
    
    private Long id;
    private String productName;
    private String productDescription;
    private String investmentType;
    private BigDecimal currentBalance;
    private BigDecimal interestRate;
    private BigDecimal maximumWithdrawalAmount;
}
