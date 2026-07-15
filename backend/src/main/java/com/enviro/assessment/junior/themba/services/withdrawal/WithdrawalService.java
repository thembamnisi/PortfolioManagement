package com.enviro.assessment.junior.themba.services.withdrawal;

import com.enviro.assessment.junior.themba.dtos.WithdrawalDTO;
import com.enviro.assessment.junior.themba.dtos.WithdrawalRequestDTO;
import com.enviro.assessment.junior.themba.entity.investor.Investor;
import com.enviro.assessment.junior.themba.entity.portfolio.Investment;
import com.enviro.assessment.junior.themba.entity.withdrawal.Withdrawal;
import com.enviro.assessment.junior.themba.exception.InvalidWithdrawalException;
import com.enviro.assessment.junior.themba.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.themba.mapper.DTOMapper;
import com.enviro.assessment.junior.themba.repositories.InvestmentRepository;
import com.enviro.assessment.junior.themba.repositories.InvestorRepository;
import com.enviro.assessment.junior.themba.repositories.WithdrawalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Withdrawal Service
 * Business logic layer for withdrawal operations
 * Implements comprehensive withdrawal validation and processing
 * 
 * Business Rules Validated:
 * Rule 1: Age > 65 for RETIREMENT type withdrawals
 * Rule 2: Withdrawal amount must not exceed current balance
 * Rule 3: Withdrawal amount must not exceed 90% of current balance
 * 
 * Methods:
 * - createWithdrawal: Create new withdrawal with full validation
 * - getAllWithdrawals: Get all withdrawals
 * - getWithdrawalById: Get specific withdrawal
 * - getWithdrawalsByInvestor: Get investor's withdrawals
 * - getWithdrawalsByInvestment: Get investment's withdrawals
 * - getWithdrawalsByStatus: Get withdrawals by status
 * 
 * AI Usage: Service structure generated with AI assistance
 * Business logic: All business rules and validation implemented manually
 */
@Service
public class WithdrawalService {
    
    @Autowired
    private WithdrawalRepository withdrawalRepository;
    
    @Autowired
    private InvestorRepository investorRepository;
    
    @Autowired
    private InvestmentRepository investmentRepository;
    
    @Autowired
    private DTOMapper dtoMapper;
    
    /**
     * Create a new withdrawal with complete business rule validation
     * 
     * Validation Process:
     * 1. Check age > 65 for retirement withdrawals
     * 2. Check withdrawal amount <= current balance
     * 3. Check withdrawal amount <= 90% of balance
     * 
     * @param withdrawalRequest - the withdrawal request DTO
     * @return WithdrawalDTO containing created withdrawal
     * @throws ResourceNotFoundException if investor or investment not found
     * @throws InvalidWithdrawalException if business rules violated
     */
    public WithdrawalDTO createWithdrawal(WithdrawalRequestDTO withdrawalRequest) {
        // Retrieve investor and investment
        Investor investor = investorRepository.findById(withdrawalRequest.getInvestorId())
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Investor not found with ID: " + withdrawalRequest.getInvestorId()));
        
        Investment investment = investmentRepository.findById(withdrawalRequest.getInvestmentId())
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Investment not found with ID: " + withdrawalRequest.getInvestmentId()));
        
        // Parse withdrawal type
        Withdrawal.WithdrawalType withdrawalType;
        try {
            withdrawalType = Withdrawal.WithdrawalType.valueOf(withdrawalRequest.getWithdrawalType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidWithdrawalException("Invalid withdrawal type: " + withdrawalRequest.getWithdrawalType());
        }
        
        // Validate Business Rules
        
        // RULE 1: Check age > 65 for retirement withdrawals
        if (withdrawalType == Withdrawal.WithdrawalType.RETIREMENT && investor.getAge() <= 65) {
            throw new InvalidWithdrawalException(
                    "Retirement withdrawal not allowed. Investor age must be greater than 65. Current age: " + investor.getAge());
        }
        
        BigDecimal withdrawalAmount = withdrawalRequest.getWithdrawalAmount();
        BigDecimal currentBalance = investment.getCurrentBalance();
        BigDecimal maximumWithdrawalAmount = investment.getMaximumWithdrawalAmount();
        
        // RULE 2: Check withdrawal amount <= current balance
        if (withdrawalAmount.compareTo(currentBalance) > 0) {
            throw new InvalidWithdrawalException(
                    "Withdrawal amount exceeds current balance. Requested: " + withdrawalAmount + 
                    ", Available: " + currentBalance);
        }
        
        // RULE 3: Check withdrawal amount <= 90% of current balance
        if (withdrawalAmount.compareTo(maximumWithdrawalAmount) > 0) {
            throw new InvalidWithdrawalException(
                    "Withdrawal amount exceeds maximum allowed (90% of balance). Requested: " + withdrawalAmount + 
                    ", Maximum: " + maximumWithdrawalAmount);
        }
        
        // All validations passed - create withdrawal
        Withdrawal withdrawal = new Withdrawal();
        withdrawal.setInvestorId(withdrawalRequest.getInvestorId());
        withdrawal.setInvestmentId(withdrawalRequest.getInvestmentId());
        withdrawal.setWithdrawalAmount(withdrawalAmount);
        withdrawal.setWithdrawalType(withdrawalType);
        withdrawal.setStatus(Withdrawal.WithdrawalStatus.PENDING);
        withdrawal.setCreatedDate(LocalDateTime.now());
        
        // Save and return
        Withdrawal savedWithdrawal = withdrawalRepository.save(withdrawal);
        return dtoMapper.withdrawalToDTO(savedWithdrawal);
    }
    
    /**
     * Retrieve all withdrawals from the database
     * @return List of WithdrawalDTOs
     */
    public List<WithdrawalDTO> getAllWithdrawals() {
        List<Withdrawal> withdrawals = withdrawalRepository.findAll();
        return withdrawals.stream()
                .map(dtoMapper::withdrawalToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve a specific withdrawal by ID
     * @param withdrawalId - the withdrawal ID
     * @return WithdrawalDTO for the withdrawal
     * @throws ResourceNotFoundException if withdrawal not found
     */
    public WithdrawalDTO getWithdrawalById(Long withdrawalId) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Withdrawal with ID " + withdrawalId + " not found"));
        
        return dtoMapper.withdrawalToDTO(withdrawal);
    }
    
    /**
     * Retrieve all withdrawals for a specific investor
     * @param investorId - the investor ID
     * @return List of WithdrawalDTOs for the investor
     */
    public List<WithdrawalDTO> getWithdrawalsByInvestor(Long investorId) {
        List<Withdrawal> withdrawals = withdrawalRepository.findByInvestorId(investorId);
        return withdrawals.stream()
                .map(dtoMapper::withdrawalToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve all withdrawals from a specific investment
     * @param investmentId - the investment ID
     * @return List of WithdrawalDTOs for the investment
     */
    public List<WithdrawalDTO> getWithdrawalsByInvestment(Long investmentId) {
        List<Withdrawal> withdrawals = withdrawalRepository.findByInvestmentId(investmentId);
        return withdrawals.stream()
                .map(dtoMapper::withdrawalToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Retrieve all withdrawals with a specific status
     * @param status - the withdrawal status
     * @return List of WithdrawalDTOs with the status
     */
    public List<WithdrawalDTO> getWithdrawalsByStatus(String status) {
        try {
            Withdrawal.WithdrawalStatus withdrawalStatus = Withdrawal.WithdrawalStatus.valueOf(status.toUpperCase());
            List<Withdrawal> withdrawals = withdrawalRepository.findByStatus(withdrawalStatus);
            return withdrawals.stream()
                    .map(dtoMapper::withdrawalToDTO)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new InvalidWithdrawalException("Invalid withdrawal status: " + status);
        }
    }
}
