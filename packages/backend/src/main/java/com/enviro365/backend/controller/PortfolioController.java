package com.enviro365.backend.controller;

import com.enviro365.backend.dto.ChatbotResponse;
import com.enviro365.backend.dto.WithdrawalResponseDTO;
import com.enviro365.backend.model.WithdrawalRequest;
import com.enviro365.backend.service.ChatbotService;
import com.enviro365.backend.service.CsvExportService;
import com.enviro365.backend.service.InvestorService;
import com.enviro365.backend.service.WithdrawalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {

    @Autowired
    private InvestorService investorService;

    @Autowired
    private WithdrawalService withdrawalService;

    @Autowired
    private ChatbotService chatbotService;

    @Autowired
    private CsvExportService csvExportService;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        response.put("service", "Enviro365 Backend");
        return ResponseEntity.ok(response);
    }

    /**
     * Retrieve investor portfolio details
     * GET /api/portfolio/{investorId}
     */
    @GetMapping("/portfolio/{investorId}")
    public ResponseEntity<?> getPortfolio(@PathVariable String investorId) {
        try {
            Map<String, Object> portfolio = investorService.getPortfolioDetails(investorId);
            
            if (portfolio == null) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Investor not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            
            return ResponseEntity.ok(portfolio);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Process withdrawal request
     * POST /api/withdrawals
     */
    @PostMapping("/withdrawals")
    public ResponseEntity<WithdrawalResponseDTO> processWithdrawal(@RequestBody WithdrawalRequest request) {
        try {
            WithdrawalResponseDTO response = withdrawalService.processWithdrawal(
                request.getInvestorId(),
                request.getAmount(),
                request.getReason(),
                request.getDurationMonths()
            );
            
            if (response.getStatus() == null || response.getStatus().name().equals("REJECTED")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            WithdrawalResponseDTO errorResponse = new WithdrawalResponseDTO();
            errorResponse.setInvestorId(request.getInvestorId());
            errorResponse.setAmount(request.getAmount());
            errorResponse.setDenialReason(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Get withdrawal history for investor
     * GET /api/withdrawals/{investorId}
     */
    @GetMapping("/withdrawals/{investorId}")
    public ResponseEntity<List<WithdrawalResponseDTO>> getWithdrawalHistory(@PathVariable String investorId) {
        try {
            List<WithdrawalResponseDTO> history = withdrawalService.getWithdrawalHistory(investorId);
            return ResponseEntity.ok(history);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get withdrawal statements for CSV export
     * GET /api/withdrawals/statements/{investorId}
     */
    @GetMapping("/withdrawals/statements/{investorId}")
    public ResponseEntity<List<Map<String, Object>>> getWithdrawalStatements(@PathVariable String investorId) {
        try {
            List<Map<String, Object>> statements = withdrawalService.getWithdrawalStatements(investorId);
            return ResponseEntity.ok(statements);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Export withdrawal history as CSV
     * GET /api/export/withdrawal-history/{investorId}
     */
    @GetMapping("/export/withdrawal-history/{investorId}")
    public ResponseEntity<String> exportWithdrawalHistoryToCsv(@PathVariable String investorId) {
        try {
            List<WithdrawalResponseDTO> history = withdrawalService.getWithdrawalHistory(investorId);
            
            if (history.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No withdrawal history found");
            }

            String csvContent = "Withdrawal ID,Investor ID,Amount (ZAR),Duration (Months),Interest Rate (%),Estimated Interest (ZAR),Status,Created At\n";
            
            for (WithdrawalResponseDTO wd : history) {
                csvContent += String.format("%d,%s,%.2f,%d,%.2f,%.2f,%s,%s\n",
                    wd.getId(),
                    wd.getInvestorId(),
                    wd.getAmount(),
                    wd.getDurationMonths(),
                    wd.getInterestRate(),
                    wd.getEstimatedInterest(),
                    wd.getStatus(),
                    wd.getCreatedAt()
                );
            }
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN);
            headers.setContentDispositionFormData("attachment", "withdrawal-history.csv");
            
            return new ResponseEntity<>(csvContent, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error exporting CSV: " + e.getMessage());
        }
    }

    /**
     * Get chatbot response for profile creation
     * POST /api/chatbot/profile-created
     */
    @PostMapping("/chatbot/profile-created")
    public ResponseEntity<ChatbotResponse> profileCreated(@RequestParam String investorName) {
        try {
            ChatbotResponse response = chatbotService.generateProfileCreatedMessage(investorName);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get chatbot message
     * GET /api/chatbot/message
     */
    @GetMapping("/chatbot/message")
    public ResponseEntity<ChatbotResponse> getChatbotMessage(@RequestParam String message) {
        try {
            ChatbotResponse response = chatbotService.generateGeneralMessage(message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
