package com.enviro.assessment.junior.themba.entity.portfolio;

import com.enviro.assessment.junior.themba.entity.investor.Investor;
import lombok.*;
import jakarta.persistence.*;

/**
 * Portfolio Entity - represents the relationship between Investor and Investment
 * Links an investor to their investments
 * 
 * Fields:
 * - id: Unique identifier
 * - portfolioName: Name of the portfolio
 * - investorId: Foreign key to investor
 * - investmentId: Foreign key to investment
 * - investor: Relationship to Investor entity
 * - investment: Relationship to Investment entity
 * 
 * AI Usage: Entity structure generated with AI assistance
 * Business logic: Relationship mapping implemented manually
 */
@Entity
@Table(name = "portfolios")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Portfolio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "portfolio_name", nullable = false)
    private String portfolioName;
    
    @Column(name = "investor_id", nullable = false)
    private Long investorId;
    
    @Column(name = "investment_id", nullable = false)
    private Long investmentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "investor_id", insertable = false, updatable = false)
    private Investor investor;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "investment_id", insertable = false, updatable = false)
    private Investment investment;
}
