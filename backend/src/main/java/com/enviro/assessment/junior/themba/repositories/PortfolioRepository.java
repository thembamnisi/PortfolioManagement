package com.enviro.assessment.junior.themba.repositories;

import com.enviro.assessment.junior.themba.entity.portfolio.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Portfolio entity
 * Provides database access methods for portfolio records
 * 
 * Custom Query Methods:
 * - findByInvestorId: Find portfolios by investor ID
 * - findByInvestmentId: Find portfolios by investment ID
 * - findByInvestorIdAndInvestmentId: Find specific portfolio
 * 
 * AI Usage: Repository structure generated with AI assistance
 */
@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    
    /**
     * Find all portfolios for a specific investor
     * @param investorId - the investor ID
     * @return list of portfolios for the investor
     */
    @Query("SELECT p FROM Portfolio p WHERE p.investorId = :investorId")
    List<Portfolio> findByInvestorId(@Param("investorId") Long investorId);
    
    /**
     * Find all portfolios containing a specific investment
     * @param investmentId - the investment ID
     * @return list of portfolios containing the investment
     */
    @Query("SELECT p FROM Portfolio p WHERE p.investmentId = :investmentId")
    List<Portfolio> findByInvestmentId(@Param("investmentId") Long investmentId);
    
    /**
     * Find a specific portfolio by investor and investment
     * @param investorId - the investor ID
     * @param investmentId - the investment ID
     * @return Optional containing portfolio if found
     */
    @Query("SELECT p FROM Portfolio p WHERE p.investorId = :investorId AND p.investmentId = :investmentId")
    Optional<Portfolio> findByInvestorIdAndInvestmentId(
            @Param("investorId") Long investorId,
            @Param("investmentId") Long investmentId);
}
