package com.enviro.assessment.junior.themba.repositories;

import com.enviro.assessment.junior.themba.entity.investor.Investor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for Investor entity
 * Provides database access methods for investor records
 * 
 * Custom Query Methods:
 * - findByEmail: Find investor by email address
 * 
 * AI Usage: Repository structure generated with AI assistance
 */
@Repository
public interface InvestorRepository extends JpaRepository<Investor, Long> {
    
    /**
     * Find investor by email address
     * @param email - the email to search for
     * @return Optional containing investor if found
     */
    @Query("SELECT i FROM Investor i WHERE i.email = :email")
    Optional<Investor> findByEmail(@Param("email") String email);
}
