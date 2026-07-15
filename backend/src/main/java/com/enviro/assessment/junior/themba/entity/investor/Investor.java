package com.enviro.assessment.junior.themba.entity.investor;

import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;

/**
 * Investor Entity - represents an individual investor in the system
 * Core entity for the investment portfolio management system
 * 
 * Fields:
 * - id: Unique identifier
 * - firstName: Investor's first name
 * - lastName: Investor's last name
 * - email: Contact email address
 * - identificationNumber: Government issued ID number
 * - investmentAccount: Account number for investments
 * - dateOfBirth: Birth date for age calculation and withdrawal eligibility
 * - age: Computed transient property (not stored in DB)
 * 
 * AI Usage: Entity structure generated with AI assistance
 * Business logic: Age calculation implemented manually for withdrawal validation
 */
@Entity
@Table(name = "investors")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Investor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    
    @Column(name = "identification_number", nullable = false, unique = true)
    private String identificationNumber;
    
    @Column(name = "investment_account", nullable = false, unique = true)
    private String investmentAccount;
    
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;
    
    /**
     * Computed age property - calculated from date of birth
     * Not persisted in the database (Transient)
     * Used for business rule validation in withdrawals
     * 
     * @return calculated age in years
     */
    @Transient
    public int getAge() {
        if (dateOfBirth == null) {
            return 0;
        }
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
