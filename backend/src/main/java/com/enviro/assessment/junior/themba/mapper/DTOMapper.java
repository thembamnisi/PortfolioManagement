package com.enviro.assessment.junior.themba.mapper;

import com.enviro.assessment.junior.themba.dtos.*;
import com.enviro.assessment.junior.themba.entity.investor.Investor;
import com.enviro.assessment.junior.themba.entity.portfolio.Investment;
import com.enviro.assessment.junior.themba.entity.portfolio.Portfolio;
import com.enviro.assessment.junior.themba.entity.withdrawal.Withdrawal;
import org.springframework.stereotype.Component;

/**
 * DTOMapper Component
 * Converts between entity objects and their corresponding DTOs
 * Responsible for entity-to-DTO and DTO-to-entity transformations
 * 
 * Methods:
 * - investorToDTO: Convert Investor entity to InvestorDTO
 * - investmentToDTO: Convert Investment entity to InvestmentDTO
 * - portfolioToDTO: Convert Portfolio entity to PortfolioDTO
 * - withdrawalToDTO: Convert Withdrawal entity to WithdrawalDTO
 * - investorDTOToEntity: Convert InvestorDTO to Investor entity
 * - investmentDTOToEntity: Convert InvestmentDTO to Investment entity
 * 
 * AI Usage: Mapper structure generated with AI assistance
 * Business logic: Entity-to-DTO/DTO-to-entity transformations implemented manually
 */
@Component
public class DTOMapper {
    
    /**
     * Convert Investor entity to InvestorDTO
     * @param investor - the investor entity
     * @return InvestorDTO with mapped values
     */
    public InvestorDTO investorToDTO(Investor investor) {
        if (investor == null) {
            return null;
        }
        
        InvestorDTO dto = new InvestorDTO();
        dto.setId(investor.getId());
        dto.setFirstName(investor.getFirstName());
        dto.setLastName(investor.getLastName());
        dto.setEmail(investor.getEmail());
        dto.setIdentificationNumber(investor.getIdentificationNumber());
        dto.setInvestmentAccount(investor.getInvestmentAccount());
        dto.setDateOfBirth(investor.getDateOfBirth());
        dto.setAge(investor.getAge());
        
        return dto;
    }
    
    /**
     * Convert Investment entity to InvestmentDTO
     * @param investment - the investment entity
     * @return InvestmentDTO with mapped values
     */
    public InvestmentDTO investmentToDTO(Investment investment) {
        if (investment == null) {
            return null;
        }
        
        InvestmentDTO dto = new InvestmentDTO();
        dto.setId(investment.getId());
        dto.setProductName(investment.getProductName());
        dto.setProductDescription(investment.getProductDescription());
        dto.setInvestmentType(investment.getInvestmentType());
        dto.setCurrentBalance(investment.getCurrentBalance());
        dto.setInterestRate(investment.getInterestRate());
        dto.setMaximumWithdrawalAmount(investment.getMaximumWithdrawalAmount());
        
        return dto;
    }
    
    /**
     * Convert Portfolio entity to PortfolioDTO
     * @param portfolio - the portfolio entity
     * @return PortfolioDTO with mapped values
     */
    public PortfolioDTO portfolioToDTO(Portfolio portfolio) {
        if (portfolio == null) {
            return null;
        }
        
        PortfolioDTO dto = new PortfolioDTO();
        dto.setId(portfolio.getId());
        dto.setPortfolioName(portfolio.getPortfolioName());
        
        if (portfolio.getInvestor() != null) {
            dto.setInvestor(investorToDTO(portfolio.getInvestor()));
        }
        
        if (portfolio.getInvestment() != null) {
            dto.setInvestment(investmentToDTO(portfolio.getInvestment()));
        }
        
        return dto;
    }
    
    /**
     * Convert Withdrawal entity to WithdrawalDTO
     * @param withdrawal - the withdrawal entity
     * @return WithdrawalDTO with mapped values
     */
    public WithdrawalDTO withdrawalToDTO(Withdrawal withdrawal) {
        if (withdrawal == null) {
            return null;
        }
        
        WithdrawalDTO dto = new WithdrawalDTO();
        dto.setId(withdrawal.getId());
        dto.setInvestorId(withdrawal.getInvestorId());
        dto.setInvestmentId(withdrawal.getInvestmentId());
        dto.setWithdrawalAmount(withdrawal.getWithdrawalAmount());
        dto.setWithdrawalType(withdrawal.getWithdrawalType().toString());
        dto.setStatus(withdrawal.getStatus().toString());
        dto.setCreatedDate(withdrawal.getCreatedDate());
        dto.setProcessedDate(withdrawal.getProcessedDate());
        dto.setRejectionReason(withdrawal.getRejectionReason());
        
        return dto;
    }
}
