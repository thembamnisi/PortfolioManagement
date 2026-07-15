package com.enviro.assessment.junior.themba.repositories;

import com.enviro.assessment.junior.themba.entity.withdrawal.Withdrawal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Withdrawal entity
 * Provides database access methods for withdrawal records
 * 
 * Custom Query Methods:
 * - findByInvestorId: Find withdrawals by investor
 * - findByInvestmentId: Find withdrawals by investment
 * - findByStatus: Find withdrawals by status
 * 
 * AI Usage: Repository structure generated with AI assistance
 */
@Repository
public interface WithdrawalRepository extends JpaRepository<Withdrawal, Long> {
    
    /**
     * Find all withdrawals for a specific investor
     * @param investorId - the investor ID
     * @return list of withdrawals for the investor
     */
    @Query("SELECT w FROM Withdrawal w WHERE w.investorId = :investorId")
    List<Withdrawal> findByInvestorId(@Param("investorId") Long investorId);
    
    /**
     * Find all withdrawals from a specific investment
     * @param investmentId - the investment ID
     * @return list of withdrawals from the investment
     */
    @Query("SELECT w FROM Withdrawal w WHERE w.investmentId = :investmentId")
    List<Withdrawal> findByInvestmentId(@Param("investmentId") Long investmentId);
    
    /**
     * Find all withdrawals with a specific status
     * @param status - the withdrawal status
     * @return list of withdrawals with the status
     */
    @Query("SELECT w FROM Withdrawal w WHERE w.status = :status")
    List<Withdrawal> findByStatus(@Param("status") Withdrawal.WithdrawalStatus status);
}
