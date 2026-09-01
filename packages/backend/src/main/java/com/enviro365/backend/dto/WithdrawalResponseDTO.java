package com.enviro365.backend.dto;

import com.enviro365.backend.model.WithdrawalStatus;

public class WithdrawalResponseDTO {
    private Long id;
    private String investorId;
    private Double amount;
    private Double balanceBefore;
    private Double balanceAfter;
    private Integer durationMonths;
    private Double interestRate;
    private Double estimatedInterest;
    private String reason;
    private WithdrawalStatus status;
    private String createdAt;
    private String denialReason;
    private String chatbotMessage;

    public WithdrawalResponseDTO() {
    }

    public WithdrawalResponseDTO(Long id, String investorId, Double amount, Double balanceBefore,
                                 Double balanceAfter, Integer durationMonths, Double interestRate,
                                 Double estimatedInterest, String reason, WithdrawalStatus status,
                                 String createdAt, String denialReason, String chatbotMessage) {
        this.id = id;
        this.investorId = investorId;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.durationMonths = durationMonths;
        this.interestRate = interestRate;
        this.estimatedInterest = estimatedInterest;
        this.reason = reason;
        this.status = status;
        this.createdAt = createdAt;
        this.denialReason = denialReason;
        this.chatbotMessage = chatbotMessage;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getBalanceBefore() {
        return balanceBefore;
    }

    public void setBalanceBefore(Double balanceBefore) {
        this.balanceBefore = balanceBefore;
    }

    public Double getBalanceAfter() {
        return balanceAfter;
    }

    public void setBalanceAfter(Double balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public Integer getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Double getEstimatedInterest() {
        return estimatedInterest;
    }

    public void setEstimatedInterest(Double estimatedInterest) {
        this.estimatedInterest = estimatedInterest;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public WithdrawalStatus getStatus() {
        return status;
    }

    public void setStatus(WithdrawalStatus status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getDenialReason() {
        return denialReason;
    }

    public void setDenialReason(String denialReason) {
        this.denialReason = denialReason;
    }

    public String getChatbotMessage() {
        return chatbotMessage;
    }

    public void setChatbotMessage(String chatbotMessage) {
        this.chatbotMessage = chatbotMessage;
    }
}
