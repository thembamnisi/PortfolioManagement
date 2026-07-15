package com.enviro.assessment.junior.themba.dtos;

import lombok.*;

/**
 * Data Transfer Object for Portfolio entity
 * Used for API request/response payloads
 * Combines investor and investment information
 * 
 * Fields:
 * - id: Portfolio unique identifier
 * - portfolioName: Name of the portfolio
 * - investor: InvestorDTO containing investor details
 * - investment: InvestmentDTO containing investment details
 * 
 * AI Usage: DTO structure generated with AI assistance
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PortfolioDTO {
    
    private Long id;
    private String portfolioName;
    private InvestorDTO investor;
    private InvestmentDTO investment;
}
