package com.enviro365.backend.model;

public class WithdrawalRequest {
    private String investorId;
    private double amount;
    private String reason;

    public WithdrawalRequest() {
    }

    public WithdrawalRequest(String investorId, double amount, String reason) {
        this.investorId = investorId;
        this.amount = amount;
        this.reason = reason;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
