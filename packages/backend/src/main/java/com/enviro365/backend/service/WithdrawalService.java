package com.enviro365.backend.service;

import com.enviro365.backend.dto.ChatbotResponse;
import com.enviro365.backend.dto.WithdrawalResponseDTO;
import com.enviro365.backend.model.Investor;
import com.enviro365.backend.model.Withdrawal;
import com.enviro365.backend.model.WithdrawalStatus;
import com.enviro365.backend.repository.WithdrawalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class WithdrawalService {

    @Autowired
    private WithdrawalRepository withdrawalRepository;

    @Autowired
    private InvestorService investorService;

    @Autowired
    private ChatbotService chatbotService;

    private static final double INTEREST_RATE = 7.4;
    private static final int MIN_CREDIT_SCORE = 600;
    private static final int RETIREMENT_AGE = 65;
    private static final double MAX_WITHDRAWAL_PERCENTAGE = 0.90;

    public WithdrawalResponseDTO processWithdrawal(String investorId, Double amount, String reason, Integer durationMonths) {
        // Get investor details
        var investor = investorService.getInvestorByInvestorId(investorId);
        
        if (investor.isEmpty()) {
            return createRejectedWithdrawalResponse(investorId, amount, "Investor not found");
        }

        Investor inv = investor.get();
        
        // Validate business rules
        String validationError = validateWithdrawal(inv, amount, reason);
        
        if (validationError != null) {
            return createRejectedWithdrawalResponse(investorId, amount, validationError);
        }

        // Calculate interest
        Double estimatedInterest = calculateInterest(amount, durationMonths);
        
        // Create withdrawal record
        Withdrawal withdrawal = new Withdrawal(
                inv,
                amount,
                inv.getAvailableCash(),
                durationMonths,
                INTEREST_RATE,
                estimatedInterest,
                reason,
                WithdrawalStatus.APPROVED
        );
        
        // Update investor balance
        Double newBalance = inv.getAvailableCash() - amount;
        inv.setAvailableCash(newBalance);
        investorService.updateInvestorBalance(investorId, newBalance);
        
        // Save withdrawal
        Withdrawal savedWithdrawal = withdrawalRepository.save(withdrawal);
        
        // Generate chatbot response
        ChatbotResponse chatbotResponse = chatbotService.generateApprovalMessage(inv.getFirstName(), amount, estimatedInterest);
        
        return convertToWithdrawalResponseDTO(savedWithdrawal, chatbotResponse.getMessage());
    }

    public WithdrawalResponseDTO createRejectedWithdrawalResponse(String investorId, Double amount, String reason) {
        WithdrawalResponseDTO response = new WithdrawalResponseDTO();
        response.setInvestorId(investorId);
        response.setAmount(amount);
        response.setStatus(WithdrawalStatus.REJECTED);
        response.setDenialReason(reason);
        
        ChatbotResponse chatbotResponse = chatbotService.generateRejectionMessage(reason);
        response.setChatbotMessage(chatbotResponse.getMessage());
        
        return response;
    }

    private String validateWithdrawal(Investor investor, Double amount, String reason) {
        // Rule 1: Retirement withdrawals only if age > 65
        if (reason.toLowerCase().contains("retirement") && investor.getAge() <= RETIREMENT_AGE) {
            return "Retirement withdrawals are only allowed for investors aged 65 or older. Your current age is " + investor.getAge() + ".";
        }

        // Rule 2: Withdrawal must not exceed balance
        if (amount > investor.getAvailableCash()) {
            return "Withdrawal amount (R" + String.format("%.2f", amount) + ") exceeds your available cash balance (R" + String.format("%.2f", investor.getAvailableCash()) + ").";
        }

        // Rule 3: Withdrawal must not exceed 90% of balance
        Double maxWithdrawal = investor.getAvailableCash() * MAX_WITHDRAWAL_PERCENTAGE;
        if (amount > maxWithdrawal) {
            return "Withdrawal amount (R" + String.format("%.2f", amount) + ") cannot exceed 90% of your balance (R" + String.format("%.2f", maxWithdrawal) + ").";
        }

        // Rule 4: User must be employed
        if (!investor.getIsEmployed()) {
            return "Withdrawals are only available for employed individuals.";
        }

        // Rule 5: Must have healthy credit score
        if (investor.getCreditScore() < MIN_CREDIT_SCORE) {
            return "Your credit score (" + investor.getCreditScore() + ") is below the minimum required score of " + MIN_CREDIT_SCORE + ".";
        }

        return null;
    }

    private Double calculateInterest(Double amount, Integer durationMonths) {
        return (amount * INTEREST_RATE * durationMonths) / (100 * 12);
    }

    public List<WithdrawalResponseDTO> getWithdrawalHistory(String investorId) {
        var investor = investorService.getInvestorByInvestorId(investorId);
        
        if (investor.isEmpty()) {
            return List.of();
        }

        List<Withdrawal> withdrawals = withdrawalRepository.findByInvestorId(investor.get().getId());
        return withdrawals.stream()
                .map(w -> convertToWithdrawalResponseDTO(w, ""))
                .collect(Collectors.toList());
    }

    public List<WithdrawalResponseDTO> getWithdrawalHistoryByDateRange(String investorId, LocalDateTime start, LocalDateTime end) {
        var investor = investorService.getInvestorByInvestorId(investorId);
        
        if (investor.isEmpty()) {
            return List.of();
        }

        List<Withdrawal> withdrawals = withdrawalRepository.findByInvestorIdAndCreatedAtBetween(investor.get().getId(), start, end);
        return withdrawals.stream()
                .map(w -> convertToWithdrawalResponseDTO(w, ""))
                .collect(Collectors.toList());
    }

    public List<Map<String, Object>> getWithdrawalStatements(String investorId) {
        List<WithdrawalResponseDTO> history = getWithdrawalHistory(investorId);
        
        return history.stream()
                .map(w -> {
                    Map<String, Object> statement = new HashMap<>();
                    statement.put("withdrawalId", w.getId());
                    statement.put("investorId", w.getInvestorId());
                    statement.put("amount", String.format("R%.2f", w.getAmount()));
                    statement.put("balanceBefore", String.format("R%.2f", w.getBalanceBefore()));
                    statement.put("balanceAfter", String.format("R%.2f", w.getBalanceAfter()));
                    statement.put("durationMonths", w.getDurationMonths());
                    statement.put("interestRate", w.getInterestRate() + "%");
                    statement.put("estimatedInterest", String.format("R%.2f", w.getEstimatedInterest()));
                    statement.put("reason", w.getReason());
                    statement.put("status", w.getStatus());
                    statement.put("createdAt", w.getCreatedAt());
                    return statement;
                })
                .collect(Collectors.toList());
    }

    private WithdrawalResponseDTO convertToWithdrawalResponseDTO(Withdrawal withdrawal, String chatbotMessage) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return new WithdrawalResponseDTO(
                withdrawal.getId(),
                withdrawal.getInvestor().getInvestorId(),
                withdrawal.getAmount(),
                withdrawal.getBalanceBefore(),
                withdrawal.getBalanceAfter(),
                withdrawal.getDurationMonths(),
                withdrawal.getInterestRate(),
                withdrawal.getEstimatedInterest(),
                withdrawal.getReason(),
                withdrawal.getStatus(),
                withdrawal.getCreatedAt().format(formatter),
                withdrawal.getDenialReason(),
                chatbotMessage
        );
    }
}
