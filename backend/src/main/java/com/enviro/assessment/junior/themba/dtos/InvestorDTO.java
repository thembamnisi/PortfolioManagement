package com.enviro.assessment.junior.themba.dtos;

import lombok.*;
import java.time.LocalDate;

/**
 * Data Transfer Object for Investor entity
 * Used for API request/response payloads
 * 
 * Fields:
 * - id: Investor unique identifier
 * - firstName: First name
 * - lastName: Last name
 * - email: Email address
 * - identificationNumber: Government ID
 * - investmentAccount: Account number
 * - dateOfBirth: Birth date
 * - age: Calculated age (computed from dateOfBirth)
 * 
 * AI Usage: DTO structure generated with AI assistance
 */
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InvestorDTO {
    
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String identificationNumber;
    private String investmentAccount;
    private LocalDate dateOfBirth;
    private Integer age;
}
