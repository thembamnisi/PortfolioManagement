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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

/**
 * Withdrawal Service Test
 * JUnit 5 and Mockito tests for withdrawal validation and business rules
 * 
 * Test Coverage:
 * - Rule 1: Age > 65 for retirement withdrawals
 * - Rule 2: Withdrawal amount <= current balance
 * - Rule 3: Withdrawal amount <= 90% of current balance
 * - Valid withdrawal creation
 * 
 * AI Usage: Test structure generated with AI assistance
 * Business logic: Test cases for business rules implemented manually
 */
@ExtendWith(MockitoExtension.class)
public class WithdrawalServiceTest {
    
    @Mock
    private WithdrawalRepository withdrawalRepository;
    
    @Mock
    private InvestorRepository investorRepository;
    
    @Mock
    private InvestmentRepository investmentRepository;
    
    @Mock
    private DTOMapper dtoMapper;
    
    @InjectMocks
    private WithdrawalService withdrawalService;
    
    private Investor investor;
    private Investment investment;
    private WithdrawalRequestDTO withdrawalRequest;
    private Withdrawal withdrawal;
    
    @BeforeEach
    public void setUp() {
        // Create test investor
        investor = new Investor();
        investor.setId(1L);
        investor.setFirstName("Test");
        investor.setLastName("Investor");
        investor.setEmail("test@example.com");
        investor.setIdentificationNumber("1234567890");
        investor.setInvestmentAccount("ACC001");
        investor.setDateOfBirth(LocalDate.of(1950, 1, 1)); // Age > 65
        
        // Create test investment
        investment = new Investment();
        investment.setId(1L);
        investment.setProductName("Test Investment");
        investment.setProductDescription("Test Description");
        investment.setInvestmentType("EQUITY");
        investment.setCurrentBalance(new BigDecimal("100000.00"));
        investment.setInterestRate(new BigDecimal("5.0"));
        
        // Create test withdrawal request
        withdrawalRequest = new WithdrawalRequestDTO();
        withdrawalRequest.setInvestorId(1L);
        withdrawalRequest.setInvestmentId(1L);
        withdrawalRequest.setWithdrawalAmount(new BigDecimal("50000.00"));
        withdrawalRequest.setWithdrawalType("PARTIAL");
        
        // Create test withdrawal
        withdrawal = new Withdrawal();
        withdrawal.setId(1L);
        withdrawal.setInvestorId(1L);
        withdrawal.setInvestmentId(1L);
        withdrawal.setWithdrawalAmount(new BigDecimal("50000.00"));
        withdrawal.setWithdrawalType(Withdrawal.WithdrawalType.PARTIAL);
        withdrawal.setStatus(Withdrawal.WithdrawalStatus.PENDING);
    }
    
    /**
     * Test RULE 1: Retirement withdrawal with age <= 65 should fail
     * Expected: InvalidWithdrawalException
     */
    @Test
    public void testRetirementWithdrawalWithInvalidAge() {
        // Arrange
        investor.setDateOfBirth(LocalDate.of(2000, 1, 1)); // Age < 25
        withdrawalRequest.setWithdrawalType("RETIREMENT");
        
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(1L)).thenReturn(Optional.of(investment));
        
        // Act & Assert
        assertThrows(InvalidWithdrawalException.class, () -> {
            withdrawalService.createWithdrawal(withdrawalRequest);
        });
    }
    
    /**
     * Test RULE 1: Retirement withdrawal with age > 65 should succeed
     * Expected: Withdrawal created successfully
     */
    @Test
    public void testRetirementWithdrawalWithValidAge() {
        // Arrange
        investor.setDateOfBirth(LocalDate.of(1950, 1, 1)); // Age > 65
        withdrawalRequest.setWithdrawalType("RETIREMENT");
        
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(1L)).thenReturn(Optional.of(investment));
        when(withdrawalRepository.save(any(Withdrawal.class))).thenReturn(withdrawal);
        
        WithdrawalDTO withdrawalDTO = new WithdrawalDTO();
        when(dtoMapper.withdrawalToDTO(any(Withdrawal.class))).thenReturn(withdrawalDTO);
        
        // Act
        WithdrawalDTO result = withdrawalService.createWithdrawal(withdrawalRequest);
        
        // Assert
        assertNotNull(result);
    }
    
    /**
     * Test RULE 2: Withdrawal exceeding current balance should fail
     * Expected: InvalidWithdrawalException
     */
    @Test
    public void testWithdrawalExceedingBalance() {
        // Arrange
        investment.setCurrentBalance(new BigDecimal("30000.00"));
        withdrawalRequest.setWithdrawalAmount(new BigDecimal("50000.00")); // Exceeds balance
        
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(1L)).thenReturn(Optional.of(investment));
        
        // Act & Assert
        assertThrows(InvalidWithdrawalException.class, () -> {
            withdrawalService.createWithdrawal(withdrawalRequest);
        });
    }
    
    /**
     * Test RULE 3: Withdrawal exceeding 90% of balance should fail
     * Expected: InvalidWithdrawalException
     */
    @Test
    public void testWithdrawalExceeding90Percent() {
        // Arrange
        investment.setCurrentBalance(new BigDecimal("100000.00"));
        withdrawalRequest.setWithdrawalAmount(new BigDecimal("95000.00")); // 95% > 90%
        
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(1L)).thenReturn(Optional.of(investment));
        
        // Act & Assert
        assertThrows(InvalidWithdrawalException.class, () -> {
            withdrawalService.createWithdrawal(withdrawalRequest);
        });
    }
    
    /**
     * Test valid withdrawal - all rules satisfied
     * Expected: Withdrawal created successfully
     */
    @Test
    public void testValidWithdrawal() {
        // Arrange
        investment.setCurrentBalance(new BigDecimal("100000.00"));
        withdrawalRequest.setWithdrawalAmount(new BigDecimal("70000.00")); // 70% of balance
        withdrawalRequest.setWithdrawalType("PARTIAL");
        
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(1L)).thenReturn(Optional.of(investment));
        when(withdrawalRepository.save(any(Withdrawal.class))).thenReturn(withdrawal);
        
        WithdrawalDTO withdrawalDTO = new WithdrawalDTO();
        when(dtoMapper.withdrawalToDTO(any(Withdrawal.class))).thenReturn(withdrawalDTO);
        
        // Act
        WithdrawalDTO result = withdrawalService.createWithdrawal(withdrawalRequest);
        
        // Assert
        assertNotNull(result);
    }
    
    /**
     * Test withdrawal with invalid investor ID
     * Expected: ResourceNotFoundException
     */
    @Test
    public void testWithdrawalWithInvalidInvestor() {
        // Arrange
        when(investorRepository.findById(999L)).thenReturn(Optional.empty());
        withdrawalRequest.setInvestorId(999L);
        
        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            withdrawalService.createWithdrawal(withdrawalRequest);
        });
    }
    
    /**
     * Test withdrawal with invalid investment ID
     * Expected: ResourceNotFoundException
     */
    @Test
    public void testWithdrawalWithInvalidInvestment() {
        // Arrange
        when(investorRepository.findById(1L)).thenReturn(Optional.of(investor));
        when(investmentRepository.findById(999L)).thenReturn(Optional.empty());
        withdrawalRequest.setInvestmentId(999L);
        
        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            withdrawalService.createWithdrawal(withdrawalRequest);
        });
    }
}
