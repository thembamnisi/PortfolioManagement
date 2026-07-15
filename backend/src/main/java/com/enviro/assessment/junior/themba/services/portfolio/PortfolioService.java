package com.enviro.assessment.junior.themba.services.portfolio;

import com.enviro.assessment.junior.themba.dtos.InvestmentDTO;
import com.enviro.assessment.junior.themba.dtos.PortfolioDTO;
import com.enviro.assessment.junior.themba.entity.portfolio.Investment;
import com.enviro.assessment.junior.themba.entity.portfolio.Portfolio;
import com.enviro.assessment.junior.themba.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.themba.mapper.DTOMapper;
import com.enviro.assessment.junior.themba.repositories.InvestmentRepository;
import com.enviro.assessment.junior.themba.repositories.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Portfolio Service
 * Business logic layer for portfolio and investment-related operations
 * Manages portfolio data and investment retrieval
 * 
 * Methods:
 * - getAllPortfolios: Retrieve all portfolios
 * - getPortfolioById: Get specific portfolio
 * - getPortfoliosByInvestor: Get all portfolios for an investor
 * - getInvestmentsByInvestor: Get all investments for an investor
 * - getInvestmentById: Get specific investment
 * 
 * AI Usage: Service structure generated with AI assistance
 * Business logic: Portfolio filtering and investment retrieval implemented manually
 */
@Service
public class PortfolioService {
    
    @Autowired
    private PortfolioRepository portfolioRepository;
    
    @Autowired
    private InvestmentRepository investmentRepository;
    
    @Autowired
    private DTOMapper dtoMapper;
    
    /**
     * Retrieve all portfolios from the database
     * @return List of PortfolioDTOs
     */
    public List<PortfolioDTO> getAllPortfolios() {
        List<Portfolio> portfolios = portfolioRepository.findAll();
        return portfolios.stream()
                .map(dtoMapper::portfolioToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve a specific portfolio by ID
     * @param portfolioId - the portfolio ID
     * @return PortfolioDTO for the portfolio
     * @throws ResourceNotFoundException if portfolio not found
     */
    public PortfolioDTO getPortfolioById(Long portfolioId) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Portfolio with ID " + portfolioId + " not found"));
        
        return dtoMapper.portfolioToDTO(portfolio);
    }
    
    /**
     * Retrieve all portfolios for a specific investor
     * @param investorId - the investor ID
     * @return List of PortfolioDTOs for the investor
     */
    public List<PortfolioDTO> getPortfoliosByInvestor(Long investorId) {
        List<Portfolio> portfolios = portfolioRepository.findByInvestorId(investorId);
        return portfolios.stream()
                .map(dtoMapper::portfolioToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve all investments for a specific investor
     * Gets all portfolios for the investor and extracts investment information
     * @param investorId - the investor ID
     * @return List of InvestmentDTOs
     */
    public List<InvestmentDTO> getInvestmentsByInvestor(Long investorId) {
        List<Portfolio> portfolios = portfolioRepository.findByInvestorId(investorId);
        return portfolios.stream()
                .map(Portfolio::getInvestment)
                .map(dtoMapper::investmentToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve a specific investment by ID
     * @param investmentId - the investment ID
     * @return InvestmentDTO for the investment
     * @throws ResourceNotFoundException if investment not found
     */
    public InvestmentDTO getInvestmentById(Long investmentId) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Investment with ID " + investmentId + " not found"));
        
        return dtoMapper.investmentToDTO(investment);
    }

    /**
     * Retrieve all investments from the database
     * @return List of InvestmentDTOs
     */
    public List<InvestmentDTO> getAllInvestments() {
        List<Investment> investments = investmentRepository.findAll();

        return investments.stream()
                .map(dtoMapper::investmentToDTO)
                .collect(Collectors.toList());
    }
}
