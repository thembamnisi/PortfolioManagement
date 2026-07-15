package com.enviro.assessment.junior.themba;

import com.enviro.assessment.junior.themba.entity.investor.Investor;
import com.enviro.assessment.junior.themba.entity.portfolio.Investment;
import com.enviro.assessment.junior.themba.entity.portfolio.Portfolio;
import com.enviro.assessment.junior.themba.repositories.InvestmentRepository;
import com.enviro.assessment.junior.themba.repositories.InvestorRepository;
import com.enviro.assessment.junior.themba.repositories.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DataLoader Configuration
 * Initializes sample data on application startup
 * Creates test data for development and demonstration
 * 
 * Sample Data Created:
 * - 3 Investors
 * - 3 Investments
 * - 5 Portfolios
 * 
 * AI Usage: DataLoader structure generated with AI assistance
 * Data: Sample investor, investment, and portfolio data created manually
 */
@Configuration
public class DataLoader {
    
    @Autowired
    private InvestorRepository investorRepository;
    
    @Autowired
    private InvestmentRepository investmentRepository;
    
    @Autowired
    private PortfolioRepository portfolioRepository;
    
    /**
     * Create sample data on application startup
     * This method runs once when the application starts
     * 
     * @return ApplicationRunner bean
     */
    @Bean
    public ApplicationRunner loadData() {
        return args -> {
            // Create Investors
            Investor investor1 = new Investor();
            investor1.setFirstName("Themba");
            investor1.setLastName("Mthembu");
            investor1.setEmail("themba@enviro365.co.za");
            investor1.setIdentificationNumber("8504134567890");
            investor1.setInvestmentAccount("ACC001");
            investor1.setDateOfBirth(LocalDate.of(1960, 4, 13));
            
            Investor investor2 = new Investor();
            investor2.setFirstName("Amelia");
            investor2.setLastName("Johnson");
            investor2.setEmail("amelia@enviro365.co.za");
            investor2.setIdentificationNumber("7506289123456");
            investor2.setInvestmentAccount("ACC002");
            investor2.setDateOfBirth(LocalDate.of(1975, 6, 28));
            
            Investor investor3 = new Investor();
            investor3.setFirstName("David");
            investor3.setLastName("Smith");
            investor3.setEmail("david@enviro365.co.za");
            investor3.setIdentificationNumber("8812123456789");
            investor3.setInvestmentAccount("ACC003");
            investor3.setDateOfBirth(LocalDate.of(1988, 12, 1));
            
            Investor savedInvestor1 = investorRepository.save(investor1);
            Investor savedInvestor2 = investorRepository.save(investor2);
            Investor savedInvestor3 = investorRepository.save(investor3);
            
            // Create Investments
            Investment investment1 = new Investment();
            investment1.setProductName("Green Energy Fund");
            investment1.setProductDescription("Investment fund focused on renewable energy projects");
            investment1.setInvestmentType("EQUITY");
            investment1.setCurrentBalance(new BigDecimal("50000.00"));
            investment1.setInterestRate(new BigDecimal("7.5"));
            
            Investment investment2 = new Investment();
            investment2.setProductName("ESG Bond Portfolio");
            investment2.setProductDescription("Fixed income securities from ESG-compliant companies");
            investment2.setInvestmentType("BOND");
            investment2.setCurrentBalance(new BigDecimal("75000.00"));
            investment2.setInterestRate(new BigDecimal("5.25"));
            
            Investment investment3 = new Investment();
            investment3.setProductName("Sustainable Agriculture Fund");
            investment3.setProductDescription("Investment in sustainable agricultural enterprises");
            investment3.setInvestmentType("EQUITY");
            investment3.setCurrentBalance(new BigDecimal("100000.00"));
            investment3.setInterestRate(new BigDecimal("6.75"));
            
            Investment savedInvestment1 = investmentRepository.save(investment1);
            Investment savedInvestment2 = investmentRepository.save(investment2);
            Investment savedInvestment3 = investmentRepository.save(investment3);
            
            // Create Portfolios
            Portfolio portfolio1 = new Portfolio();
            portfolio1.setPortfolioName("Themba's Retirement Portfolio");
            portfolio1.setInvestorId(savedInvestor1.getId());
            portfolio1.setInvestmentId(savedInvestment1.getId());
            portfolioRepository.save(portfolio1);
            
            Portfolio portfolio2 = new Portfolio();
            portfolio2.setPortfolioName("Themba's Bonds Portfolio");
            portfolio2.setInvestorId(savedInvestor1.getId());
            portfolio2.setInvestmentId(savedInvestment2.getId());
            portfolioRepository.save(portfolio2);
            
            Portfolio portfolio3 = new Portfolio();
            portfolio3.setPortfolioName("Amelia's Growth Portfolio");
            portfolio3.setInvestorId(savedInvestor2.getId());
            portfolio3.setInvestmentId(savedInvestment1.getId());
            portfolioRepository.save(portfolio3);
            
            Portfolio portfolio4 = new Portfolio();
            portfolio4.setPortfolioName("Amelia's Income Portfolio");
            portfolio4.setInvestorId(savedInvestor2.getId());
            portfolio4.setInvestmentId(savedInvestment3.getId());
            portfolioRepository.save(portfolio4);
            
            Portfolio portfolio5 = new Portfolio();
            portfolio5.setPortfolioName("David's Diversified Portfolio");
            portfolio5.setInvestorId(savedInvestor3.getId());
            portfolio5.setInvestmentId(savedInvestment2.getId());
            portfolioRepository.save(portfolio5);
            
            System.out.println("Sample data loaded successfully!");
            System.out.println("- 3 Investors created");
            System.out.println("- 3 Investments created");
            System.out.println("- 5 Portfolios created");
        };
    }
}
