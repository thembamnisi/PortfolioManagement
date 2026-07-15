package com.enviro.assessment.junior.themba.entity.portfolio;

import lombok.*;
import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Investment Entity - represents an investment product
 * Contains product details and financial information
 * 
 * Fields:
 * - id: Unique identifier
 * - productName: Name of the investment product
 * - productDescription: Detailed description of the product
 * - investmentType: Type/category of investment
 * - currentBalance: Current investment amount
 * - interestRate: Annual interest rate
 * - maximumWithdrawalAmount: Calculated field (90% of current balance)
 * 
 * Business Rule:
 * - Maximum withdrawal is limited to 90% of current balance
 * 
 * AI Usage: Entity structure generated with AI assistance
 * Business logic: Maximum withdrawal calculation implemented manually
 */
@Entity
@Table(name = "investments")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Investment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "product_name", nullable = false)
    private String productName;
    
    @Column(name = "product_description")
    private String productDescription;
    
    @Column(name = "investment_type", nullable = false)
    private String investmentType;
    
    @Column(name = "current_balance", nullable = false, precision = 19, scale = 2)
    private BigDecimal currentBalance;
    
    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;
    
    /**
     * Calculate the maximum withdrawal amount
     * Business Rule: 90% of current balance
     * 
     * @return maximum amount that can be withdrawn (90% of current balance)
     */
    @Transient
    public BigDecimal getMaximumWithdrawalAmount() {
        if (currentBalance == null) {
            return BigDecimal.ZERO;
        }
        return currentBalance.multiply(new BigDecimal("0.90"));
    }
}
