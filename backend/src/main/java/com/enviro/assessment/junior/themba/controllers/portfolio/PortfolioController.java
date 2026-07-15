package com.enviro.assessment.junior.themba.controllers.portfolio;

import com.enviro.assessment.junior.themba.dtos.InvestmentDTO;
import com.enviro.assessment.junior.themba.dtos.PortfolioDTO;
import com.enviro.assessment.junior.themba.services.portfolio.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Portfolio Controller
 * REST API endpoints for portfolio and investment-related operations
 * Provides endpoints for portfolio and investment management
 * 
 * Endpoints:
 * - GET /api/portfolios - Get all portfolios
 * - GET /api/portfolios/{id} - Get portfolio by ID
 * - GET /api/portfolios/investor/{investorId} - Get portfolios by investor
 * - GET /api/portfolios/investor/{investorId}/investments - Get investments by investor
 * - GET /api/investments/{id} - Get investment by ID
 * 
 * AI Usage: Controller structure generated with AI assistance
 * Business logic: Portfolio service integration implemented manually
 */
@RestController
@RequestMapping("/api/portfolios")
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {
    
    @Autowired
    private PortfolioService portfolioService;
    
    /**
     * Get all portfolios
     * @return ResponseEntity with list of PortfolioDTOs
     */
    @GetMapping
    public ResponseEntity<List<PortfolioDTO>> getAllPortfolios() {
        List<PortfolioDTO> portfolios = portfolioService.getAllPortfolios();
        return new ResponseEntity<>(portfolios, HttpStatus.OK);
    }
    
        /**
     * Get all investments
     * @return list of investments
     */
    @GetMapping("/investments")
    public ResponseEntity<List<InvestmentDTO>> getAllInvestments() {
        List<InvestmentDTO> investments = portfolioService.getAllInvestments();
        return new ResponseEntity<>(investments, HttpStatus.OK);
    }

    /**
     * Get portfolio by ID
     * @param id - the portfolio ID
     * @return ResponseEntity with PortfolioDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<PortfolioDTO> getPortfolioById(@PathVariable Long id) {
        PortfolioDTO portfolio = portfolioService.getPortfolioById(id);
        return new ResponseEntity<>(portfolio, HttpStatus.OK);
    }
    
    /**
     * Get all portfolios for a specific investor
     * @param investorId - the investor ID
     * @return ResponseEntity with list of PortfolioDTOs
     */
    @GetMapping("/investor/{investorId}")
    public ResponseEntity<List<PortfolioDTO>> getPortfoliosByInvestor(@PathVariable Long investorId) {
        List<PortfolioDTO> portfolios = portfolioService.getPortfoliosByInvestor(investorId);
        return new ResponseEntity<>(portfolios, HttpStatus.OK);
    }
    
    /**
     * Get all investments for a specific investor
     * @param investorId - the investor ID
     * @return ResponseEntity with list of InvestmentDTOs
     */
    @GetMapping("/investor/{investorId}/investments")
    public ResponseEntity<List<InvestmentDTO>> getInvestmentsByInvestor(@PathVariable Long investorId) {
        List<InvestmentDTO> investments = portfolioService.getInvestmentsByInvestor(investorId);
        return new ResponseEntity<>(investments, HttpStatus.OK);
    }
    
    /**
     * Get investment by ID
     * @param id - the investment ID
     * @return ResponseEntity with InvestmentDTO
     */
    @GetMapping("/investments/{id}")
    public ResponseEntity<InvestmentDTO> getInvestmentById(@PathVariable Long id) {
        InvestmentDTO investment = portfolioService.getInvestmentById(id);
        return new ResponseEntity<>(investment, HttpStatus.OK);
    }

    
}
