package com.enviro.assessment.junior.themba.controllers.investor;

import com.enviro.assessment.junior.themba.dtos.InvestorDTO;
import com.enviro.assessment.junior.themba.services.investor.InvestorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Investor Controller
 * REST API endpoints for investor-related operations
 * Provides endpoints for investor CRUD operations
 * 
 * Endpoints:
 * - GET /api/investors - Get all investors
 * - GET /api/investors/{id} - Get investor by ID
 * - GET /api/investors/email/{email} - Get investor by email
 * 
 * AI Usage: Controller structure generated with AI assistance
 * Business logic: Investor service integration implemented manually
 */
@RestController
@RequestMapping("/api/investors")
@CrossOrigin(origins = "*", maxAge = 3600)
public class InvestorController {
    
    @Autowired
    private InvestorService investorService;
    
    /**
     * Get all investors
     * @return ResponseEntity with list of InvestorDTOs
     */
    @GetMapping
    public ResponseEntity<List<InvestorDTO>> getAllInvestors() {
        List<InvestorDTO> investors = investorService.getAllInvestors();
        return new ResponseEntity<>(investors, HttpStatus.OK);
    }
    
    /**
     * Get investor by ID
     * @param id - the investor ID
     * @return ResponseEntity with InvestorDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<InvestorDTO> getInvestorById(@PathVariable Long id) {
        InvestorDTO investor = investorService.getInvestorById(id);
        return new ResponseEntity<>(investor, HttpStatus.OK);
    }
    
    /**
     * Get investor by email
     * @param email - the investor email
     * @return ResponseEntity with InvestorDTO
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<InvestorDTO> getInvestorByEmail(@PathVariable String email) {
        InvestorDTO investor = investorService.getInvestorByEmail(email);
        return new ResponseEntity<>(investor, HttpStatus.OK);
    }
}
