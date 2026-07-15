package com.enviro.assessment.junior.themba.services.investor;

import com.enviro.assessment.junior.themba.dtos.InvestorDTO;
import com.enviro.assessment.junior.themba.entity.investor.Investor;
import com.enviro.assessment.junior.themba.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.themba.mapper.DTOMapper;
import com.enviro.assessment.junior.themba.repositories.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Investor Service
 * Business logic layer for investor-related operations
 * Handles investor data retrieval and management
 * 
 * Methods:
 * - getAllInvestors: Retrieve all investors
 * - getInvestorById: Get specific investor by ID
 * - getInvestorByEmail: Get specific investor by email
 * 
 * AI Usage: Service structure generated with AI assistance
 * Business logic: Exception handling and filtering implemented manually
 */
@Service
public class InvestorService {
    
    @Autowired
    private InvestorRepository investorRepository;
    
    @Autowired
    private DTOMapper dtoMapper;
    
    /**
     * Retrieve all investors from the database
     * @return List of InvestorDTOs
     */
    public List<InvestorDTO> getAllInvestors() {
        List<Investor> investors = investorRepository.findAll();
        return investors.stream()
                .map(dtoMapper::investorToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve a specific investor by ID
     * @param investorId - the investor ID
     * @return InvestorDTO for the investor
     * @throws ResourceNotFoundException if investor not found
     */
    public InvestorDTO getInvestorById(Long investorId) {
        Investor investor = investorRepository.findById(investorId)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Investor with ID " + investorId + " not found"));
        
        return dtoMapper.investorToDTO(investor);
    }
    
    /**
     * Retrieve a specific investor by email address
     * @param email - the email address
     * @return InvestorDTO for the investor
     * @throws ResourceNotFoundException if investor not found
     */
    public InvestorDTO getInvestorByEmail(String email) {
        Investor investor = investorRepository.findByEmail(email)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Investor with email " + email + " not found"));
        
        return dtoMapper.investorToDTO(investor);
    }
}
