package com.enviro.assessment.junior.themba.controllers.withdrawal;

import com.enviro.assessment.junior.themba.dtos.WithdrawalDTO;
import com.enviro.assessment.junior.themba.dtos.WithdrawalRequestDTO;
import com.enviro.assessment.junior.themba.services.withdrawal.WithdrawalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Withdrawal Controller
 * REST API endpoints for withdrawal-related operations
 * Provides endpoints for withdrawal creation, retrieval, and CSV export
 * 
 * Endpoints:
 * - GET /api/withdrawals - Get all withdrawals
 * - GET /api/withdrawals/{id} - Get withdrawal by ID
 * - GET /api/withdrawals/investor/{investorId} - Get investor's withdrawals
 * - GET /api/withdrawals/investment/{investmentId} - Get investment's withdrawals
 * - GET /api/withdrawals/status/{status} - Get withdrawals by status
 * - GET /api/withdrawals/export/csv - Export all withdrawals as CSV
 * - POST /api/withdrawals - Create new withdrawal
 * 
 * AI Usage: Controller structure generated with AI assistance
 * Business logic: Withdrawal service integration and CSV export implemented manually
 */
@RestController
@RequestMapping("/api/withdrawals")
@CrossOrigin(origins = "http://localhost:3000")
public class WithdrawalController {
    
    @Autowired
    private WithdrawalService withdrawalService;
    
    /**
     * Get all withdrawals
     * @return ResponseEntity with list of WithdrawalDTOs
     */
    @GetMapping
    public ResponseEntity<List<WithdrawalDTO>> getAllWithdrawals() {
        List<WithdrawalDTO> withdrawals = withdrawalService.getAllWithdrawals();
        return new ResponseEntity<>(withdrawals, HttpStatus.OK);
    }
    
    /**
     * Get withdrawal by ID
     * @param id - the withdrawal ID
     * @return ResponseEntity with WithdrawalDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<WithdrawalDTO> getWithdrawalById(@PathVariable Long id) {
        WithdrawalDTO withdrawal = withdrawalService.getWithdrawalById(id);
        return new ResponseEntity<>(withdrawal, HttpStatus.OK);
    }
    
    /**
     * Get all withdrawals for a specific investor
     * @param investorId - the investor ID
     * @return ResponseEntity with list of WithdrawalDTOs
     */
    @GetMapping("/investor/{investorId}")
    public ResponseEntity<List<WithdrawalDTO>> getWithdrawalsByInvestor(@PathVariable Long investorId) {
        List<WithdrawalDTO> withdrawals = withdrawalService.getWithdrawalsByInvestor(investorId);
        return new ResponseEntity<>(withdrawals, HttpStatus.OK);
    }
    
    /**
     * Get all withdrawals from a specific investment
     * @param investmentId - the investment ID
     * @return ResponseEntity with list of WithdrawalDTOs
     */
    @GetMapping("/investment/{investmentId}")
    public ResponseEntity<List<WithdrawalDTO>> getWithdrawalsByInvestment(@PathVariable Long investmentId) {
        List<WithdrawalDTO> withdrawals = withdrawalService.getWithdrawalsByInvestment(investmentId);
        return new ResponseEntity<>(withdrawals, HttpStatus.OK);
    }
    
    /**
     * Get all withdrawals with a specific status
     * @param status - the withdrawal status (PENDING, APPROVED, REJECTED)
     * @return ResponseEntity with list of WithdrawalDTOs
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<WithdrawalDTO>> getWithdrawalsByStatus(@PathVariable String status) {
        List<WithdrawalDTO> withdrawals = withdrawalService.getWithdrawalsByStatus(status);
        return new ResponseEntity<>(withdrawals, HttpStatus.OK);
    }
    
    /**
     * Export all withdrawals as CSV file
     * @return ResponseEntity with CSV content
     */
    @GetMapping("/export/csv")
    public ResponseEntity<String> exportWithdrawalsToCSV() {
        List<WithdrawalDTO> withdrawals = withdrawalService.getAllWithdrawals();
        
        // Build CSV header
        StringBuilder csv = new StringBuilder();
        csv.append("ID,Investor ID,Investment ID,Amount,Type,Status,Created Date,Processed Date,Rejection Reason\n");
        
        // Build CSV rows
        for (WithdrawalDTO withdrawal : withdrawals) {
            csv.append(withdrawal.getId()).append(",");
            csv.append(withdrawal.getInvestorId()).append(",");
            csv.append(withdrawal.getInvestmentId()).append(",");
            csv.append(withdrawal.getWithdrawalAmount()).append(",");
            csv.append(withdrawal.getWithdrawalType()).append(",");
            csv.append(withdrawal.getStatus()).append(",");
            csv.append(withdrawal.getCreatedDate()).append(",");
            csv.append(withdrawal.getProcessedDate()).append(",");
            csv.append(withdrawal.getRejectionReason() != null ? withdrawal.getRejectionReason() : "").append("\n");
        }
        
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=withdrawals.csv")
                .header("Content-Type", "text/csv; charset=utf-8")
                .body(csv.toString());
    }
    
    /**
     * Create a new withdrawal
     * Validates input and applies all business rules
     * @param withdrawalRequest - the withdrawal request DTO with @Valid annotation
     * @return ResponseEntity with created WithdrawalDTO (HTTP 201)
     */
    @PostMapping
    public ResponseEntity<WithdrawalDTO> createWithdrawal(@Valid @RequestBody WithdrawalRequestDTO withdrawalRequest) {
        WithdrawalDTO withdrawal = withdrawalService.createWithdrawal(withdrawalRequest);
        return new ResponseEntity<>(withdrawal, HttpStatus.CREATED);
    }
}
