package com.enviro.assessment.junior.themba.entity.withdrawal;

import lombok.*;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Withdrawal Entity - represents a withdrawal request from an investment
 * Tracks withdrawal status, amounts, and business rule validation
 * 
 * Fields:
 * - id: Unique identifier
 * - investorId: Reference to the investor making the withdrawal
 * - investmentId: Reference to the investment being withdrawn from
 * - withdrawalAmount: Amount being requested to withdraw
 * - withdrawalType: Type of withdrawal (PARTIAL/FULL/RETIREMENT)
 * - status: Current status of withdrawal (PENDING/APPROVED/REJECTED)
 * - createdDate: When the withdrawal request was created
 * - processedDate: When the withdrawal was approved/rejected
 * - rejectionReason: Reason for rejection if applicable
 * 
 * Business Rules Validated:
 * 1. Age > 65 for RETIREMENT withdrawals
 * 2. Withdrawal amount <= current balance
 * 3. Withdrawal amount <= 90% of current balance
 * 
 * AI Usage: Entity structure generated with AI assistance
 * Business logic: Withdrawal status tracking and reason capture implemented manually
 */
@Entity
@Table(name = "withdrawals")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Withdrawal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "investor_id", nullable = false)
    private Long investorId;
    
    @Column(name = "investment_id", nullable = false)
    private Long investmentId;
    
    @Column(name = "withdrawal_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal withdrawalAmount;
    
    @Column(name = "withdrawal_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private WithdrawalType withdrawalType;
    
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private WithdrawalStatus status;
    
    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;
    
    @Column(name = "processed_date")
    private LocalDateTime processedDate;
    
    @Column(name = "rejection_reason")
    private String rejectionReason;
    
    /**
     * Enum for withdrawal types
     * PARTIAL: Withdraw a portion of the investment
     * FULL: Withdraw the entire investment
     * RETIREMENT: Withdraw for retirement purposes (age-restricted)
     */
    public enum WithdrawalType {
        PARTIAL,
        FULL,
        RETIREMENT
    }
    
    /**
     * Enum for withdrawal statuses
     * PENDING: Awaiting approval/processing
     * APPROVED: Withdrawal has been approved
     * REJECTED: Withdrawal has been rejected
     */
    public enum WithdrawalStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
}
