package com.enviro.assessment.junior.themba.repositories;

import com.enviro.assessment.junior.themba.entity.portfolio.Investment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Investment entity
 * Provides database access methods for investment records
 * 
 * AI Usage: Repository structure generated with AI assistance
 */
@Repository
public interface InvestmentRepository extends JpaRepository<Investment, Long> {
    
}
